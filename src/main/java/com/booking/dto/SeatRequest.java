package com.booking.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SeatRequest {
    private String seatNumber;
    private Long screenId;
}
