package com.booking.service;

import com.booking.dto.BookingRequest;
import com.booking.model.Booking;

public interface BookingService {

    Booking bookTickets(BookingRequest request);
}
