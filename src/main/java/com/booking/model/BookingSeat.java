package com.booking.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Setter
@Getter
@Entity
public class BookingSeat {
    @Id
    @GeneratedValue
    private Long id;

    @ManyToOne
    private Booking booking;

    @ManyToOne
    private Seat seat;

}
