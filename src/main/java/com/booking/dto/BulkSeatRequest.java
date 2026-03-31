package com.booking.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class BulkSeatRequest {
    private Long screenId;
    private List<String> seatNumbers;
}
