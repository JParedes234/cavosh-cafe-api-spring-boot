package com.cavosh.cavoshapi.service;

import com.cavosh.cavoshapi.dto.auth.LoginRequest;
import com.cavosh.cavoshapi.dto.auth.LoginResponse;
import com.cavosh.cavoshapi.dto.auth.RegisterRequest;
import com.cavosh.cavoshapi.entity.auth.Person;
import com.cavosh.cavoshapi.entity.auth.User;
import com.cavosh.cavoshapi.entity.auth.UserPreference;
import com.cavosh.cavoshapi.repository.PersonRepository;
import com.cavosh.cavoshapi.repository.UserPreferenceRepository;
import com.cavosh.cavoshapi.repository.UserRepository;

import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final PersonRepository personRepository;
    private final UserPreferenceRepository preferenceRepository;
    private final HttpSession session;

    @Transactional
    public LoginResponse login(LoginRequest request) {

        User user = userRepository.findByEmail(request.email())
                .orElseThrow(() -> new RuntimeException("Credenciales inválidas"));

        if (!Boolean.TRUE.equals(user.getIsActive())) {
            throw new RuntimeException("Usuario inactivo");
        }

        if (!request.password().equals(user.getPasswordHash())) {
            throw new RuntimeException("Credenciales inválidas");
        }

        user.setLastLoginAt(LocalDateTime.now());
        userRepository.save(user);

        // Guardar datos en sesión HTTP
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

        // Crear persona
        Person person = Person.builder()
                .fullName(request.fullName())
                .build();
        person = personRepository.save(person);

        // Crear usuario
        User user = User.builder()
                .person(person)
                .email(request.email())
                .passwordHash(request.password())  // plaintext
                .isActive(true)
                .build();

        user = userRepository.save(user);

        if (!preferenceRepository.existsById(user.getId())) {
            UserPreference pref = UserPreference.builder()
                    .user(user)
                    .build();
            preferenceRepository.save(pref);
        }

        // Auto-login tras registrarse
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
