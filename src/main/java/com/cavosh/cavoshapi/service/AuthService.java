package com.cavosh.cavoshapi.service;

import com.cavosh.cavoshapi.dto.auth.LoginRequest;
import com.cavosh.cavoshapi.dto.auth.LoginResponse;
import com.cavosh.cavoshapi.dto.auth.RegisterRequest;
import com.cavosh.cavoshapi.entity.auth.Person;
import com.cavosh.cavoshapi.entity.auth.User;
import com.cavosh.cavoshapi.entity.auth.UserPreference;
import com.cavosh.cavoshapi.repository.PersonRepository;
import com.cavosh.cavoshapi.repository.UserRepository;
import com.cavosh.cavoshapi.repository.UserPreferenceRepository;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.sql.Timestamp;
import java.time.Instant;

@Service
public class AuthService {

    @Autowired private UserRepository userRepository;
    @Autowired private PersonRepository personRepository;
    @Autowired private UserPreferenceRepository preferenceRepository;
    @Autowired private HttpSession session;

    @Transactional
    public LoginResponse login(LoginRequest request) {
        User user = userRepository.findByEmail(request.email())
                .orElseThrow(() -> new RuntimeException("Credenciales inválidas"));

        if (!user.getIsActive()) {
            throw new RuntimeException("Usuario inactivo");
        }

        if (!request.password().equals(user.getPassword())) {
            throw new RuntimeException("Credenciales inválidas");
        }

        user.setLastLoginAt(Timestamp.from(Instant.now()));
        userRepository.save(user);

        session.setAttribute("USER_ID", user.getId());
        session.setAttribute("USER_EMAIL", user.getEmail());

        return new LoginResponse(
            user.getId(),
            user.getPerson().getFullName(),
            user.getEmail(),
            user.getIsActive(),
            session.getId()
        );
    }

    @Transactional
    public LoginResponse register(RegisterRequest request) {
        if (userRepository.existsByEmail(request.email())) {
            throw new RuntimeException("Email ya registrado");
        }

        Person person = Person.builder().fullName(request.fullName()).build();
        person = personRepository.save(person);

        User user = User.builder()
                .person(person)
                .email(request.email())
                .password(request.password())
                .isActive(true)
                .build();
        user = userRepository.save(user);

        if (!preferenceRepository.existsById(user.getId())) {
            UserPreference pref = UserPreference.builder()
                    .userId(user.getId())
                    .user(user)
                    .build();
            preferenceRepository.save(pref);
        }

        session.setAttribute("USER_ID", user.getId());
        session.setAttribute("USER_EMAIL", user.getEmail());

        return new LoginResponse(
            user.getId(),
            person.getFullName(),
            user.getEmail(),
            true,
            session.getId()
        );
    }

    public void logout() {
        session.invalidate();
    }

    public Long getCurrentUserId() {
        return (Long) session.getAttribute("USER_ID");
    }
}
