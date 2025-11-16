package com.cavosh.cavoshapi.repository;

import com.cavosh.cavoshapi.entity.auth.Person;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PersonRepository extends JpaRepository<Person, Long> {}
