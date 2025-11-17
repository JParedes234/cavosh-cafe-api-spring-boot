package com.cavosh.cavoshapi.entity.auth;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "people")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Person {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "full_name", nullable = false, length = 100)
    private String fullName;
}
