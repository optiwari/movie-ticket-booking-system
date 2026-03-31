package com.booking.controller;

import com.booking.dto.BulkSeatRequest;
import com.booking.dto.SeatRequest;
import com.booking.dto.ShowResponse;
import com.booking.model.Seat;
import com.booking.service.SeatService;
import com.booking.service.ShowService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("api/v1/seats")
public class SeatController {

    private final SeatService seatService;

    @PostMapping
    public ResponseEntity<Seat> createSeat(@RequestBody SeatRequest request) {
        Seat seat = seatService.createSeat(request);
        return ResponseEntity.ok(seat);
    }

    @PostMapping("/bulk")
    public ResponseEntity<List<Seat>> createBulkSeats(
            @RequestBody BulkSeatRequest request) {

        List<Seat> seats = seatService.createBulkSeats(request);
        return ResponseEntity.ok(seats);
    }
}
