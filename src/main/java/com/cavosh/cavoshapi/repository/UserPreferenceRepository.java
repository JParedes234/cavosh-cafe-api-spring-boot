package com.cavosh.cavoshapi.repository;

import com.cavosh.cavoshapi.entity.auth.UserPreference;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserPreferenceRepository extends JpaRepository<UserPreference, Long> {}
