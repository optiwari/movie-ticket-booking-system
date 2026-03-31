package com.booking.service.impl;

import com.booking.dto.BookingRequest;
import com.booking.model.*;
import com.booking.repository.BookingRepository;
import com.booking.repository.BookingSeatRepository;
import com.booking.repository.SeatRepository;
import com.booking.repository.ShowRepository;
import com.booking.service.BookingService;
import com.booking.service.SeatLockService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@RequiredArgsConstructor
@Service
public class BookingServiceImpl implements BookingService {

    private final ShowRepository showRepository;

    private final SeatRepository seatRepository;

    private final BookingRepository bookingRepository;

    private final BookingSeatRepository bookingSeatRepository;

    private final SeatLockService lockService;

    @Transactional
    public Booking bookTickets(BookingRequest request) {

        Show show = showRepository.findById(request.getShowId())
                .orElseThrow(() -> new RuntimeException("Show not found"));

        // 1. Lock seats
        for (Long seatId : request.getSeatIds()) {
            if (!lockService.lock(seatId)) {
                throw new RuntimeException("Seat already booked: " + seatId);
            }
        }

        try {
            // 2. Price calculation
            double totalPrice = show.getPrice() * request.getSeatIds().size();

            // 3. Create booking
            Booking booking = new Booking();
            booking.setUserId(request.getUserId());
            booking.setShow(show);
            booking.setStatus(BookingStatus.PENDING);
            booking.setTotalPrice(totalPrice);

            booking = bookingRepository.save(booking);

            // 4. Save seats
            for (Long seatId : request.getSeatIds()) {

                Seat seat = seatRepository.findById(seatId)
                        .orElseThrow();

                BookingSeat bs = new BookingSeat();
                bs.setBooking(booking);
                bs.setSeat(seat);

                bookingSeatRepository.save(bs);
            }

            // 5. Mark success
            booking.setStatus(BookingStatus.CONFIRMED);
            bookingRepository.save(booking);

            return booking;

        } catch (Exception e) {
            request.getSeatIds().forEach(lockService::unlock);
            throw e;
        }
    }
}

