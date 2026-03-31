package com.booking.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class BookingRequest {
    private Long userId;
    private Long showId;
    private List<Long> seatIds;
}
