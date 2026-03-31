package com.booking.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
@Entity
public class Movie {
    @Id
    @GeneratedValue
    private Long id;

    private String name;
    private String language;
    private String genre;

}
