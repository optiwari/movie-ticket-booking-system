package com.booking.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
@Entity
public class Screen {
    @Id
    @GeneratedValue
    private Long id;

    private String name;

    @ManyToOne
    private Theatre theatre;

}
