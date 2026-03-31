package com.booking.controller;

import com.booking.dto.BookingRequest;
import com.booking.model.Booking;
import com.booking.service.BookingService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RequiredArgsConstructor
@RestController
@RequestMapping("api/v1/bookings")
public class BookingController {
    private final BookingService bookingService;

    @PostMapping
    public Booking book(@RequestBody BookingRequest request) {
        return bookingService.bookTickets(request);
    }
}
