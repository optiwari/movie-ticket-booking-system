package com.booking.dto;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalTime;

@Getter
@Setter
public class ShowDTO {
    private Long showId;
    private LocalTime time;
    private double price;

    public ShowDTO(Long showId, LocalTime time, double price) {
        this.showId = showId;
        this.time = time;
        this.price = price;
    }
}
