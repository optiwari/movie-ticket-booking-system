package com.booking.service.impl;

import com.booking.dto.BulkSeatRequest;
import com.booking.dto.SeatRequest;
import com.booking.model.Screen;
import com.booking.model.Seat;
import com.booking.repository.ScreenRepository;
import com.booking.repository.SeatRepository;
import com.booking.service.SeatService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SeatServiceImpl implements SeatService {
    @Autowired
    private SeatRepository seatRepository;

    @Autowired
    private ScreenRepository screenRepository;

    public Seat createSeat(SeatRequest request) {

        Screen screen = screenRepository.findById(request.getScreenId())
                .orElseThrow(() -> new RuntimeException("Screen not found"));

        Seat seat = new Seat();
        seat.setSeatNumber(request.getSeatNumber());
        seat.setScreen(screen);

        return seatRepository.save(seat);
    }

    public List<Seat> createBulkSeats(BulkSeatRequest request) {

        Screen screen = screenRepository.findById(request.getScreenId())
                .orElseThrow(() -> new RuntimeException("Screen not found"));

        List<Seat> seats = request.getSeatNumbers().stream()
                .map(num -> {
                    Seat s = new Seat();
                    s.setSeatNumber(num);
                    s.setScreen(screen);
                    return s;
                })
                .toList();

        return seatRepository.saveAll(seats);
    }
}
