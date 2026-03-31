package com.booking.service;

import com.booking.dto.BulkSeatRequest;
import com.booking.dto.SeatRequest;
import com.booking.model.Seat;

import java.util.List;

public interface SeatService {
    Seat createSeat(SeatRequest request);
    List<Seat> createBulkSeats(BulkSeatRequest request);
}
