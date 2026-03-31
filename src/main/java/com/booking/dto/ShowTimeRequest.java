package com.booking.dto;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalTime;

@Getter
@Setter
public class ShowTimeRequest {
    private LocalTime showTime;
    private double price;
}
