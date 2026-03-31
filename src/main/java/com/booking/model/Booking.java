package com.booking.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Setter
@Getter
@Entity
public class Booking {
    @Id
    @GeneratedValue
    private Long id;

    private Long userId;

    @ManyToOne
    private Show show;

    @Enumerated(EnumType.STRING)
    private BookingStatus status;

    private double totalPrice;
}
