package com.cavosh.cavoshapi.entity.auth;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "user_preferences")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class UserPreference {
    @Id
    @Column(name = "user_id")
    private Long userId;

    @OneToOne
    @MapsId
    @JoinColumn(name = "user_id")
    private User user;

    @Column(name = "receive_notifications")
    private Boolean receiveNotifications = true;

    @Column(name = "share_location_data")
    private Boolean shareLocationData = false;

    @Column(name = "student_discount")
    private Boolean studentDiscount = false;

    @Column(name = "currency_code", length = 3)
    private String currencyCode = "PLN";

    @Column(name = "updated_at")
    private java.sql.Timestamp updatedAt = new java.sql.Timestamp(System.currentTimeMillis());
}
