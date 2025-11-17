package com.cavosh.cavoshapi.entity.auth;

import com.cavosh.cavoshapi.entity.shared.Currency;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "user_preferences")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserPreference {

    @Id
    @Column(name = "user_id")
    private Long userId;

    @Column(name = "receive_notifications")
    private Boolean receiveNotifications;

    @Column(name = "share_location_data")
    private Boolean shareLocationData;

    @Column(name = "student_discount")
    private Boolean studentDiscount;

    @ManyToOne
    @JoinColumn(name = "currency_code")
    private Currency currency;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @OneToOne
    @MapsId
    @JoinColumn(name = "user_id")
    private User user;

    @PrePersist
    public void prePersist() {
        if (receiveNotifications == null) receiveNotifications = true;
        if (shareLocationData == null) shareLocationData = false;
        if (studentDiscount == null) studentDiscount = false;
        if (currency == null) currency = Currency.builder().id("PLN").build();
        updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    public void preUpdate() {
        updatedAt = LocalDateTime.now();
    }
}
