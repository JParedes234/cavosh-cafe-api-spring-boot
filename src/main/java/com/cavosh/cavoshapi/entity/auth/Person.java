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

    @Column(name = "created_at", updatable = false)
    private java.sql.Timestamp createdAt = new java.sql.Timestamp(System.currentTimeMillis());

    @Column(name = "updated_at")
    private java.sql.Timestamp updatedAt = new java.sql.Timestamp(System.currentTimeMillis());
}
