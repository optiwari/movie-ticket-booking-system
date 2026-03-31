package com.booking.service.impl;

import com.booking.service.SeatLockService;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class SeatLockServiceImpl implements SeatLockService {

    private final Map<Long, Boolean> lockedSeats = new ConcurrentHashMap<>();

    public boolean lock(Long seatId) {
        return lockedSeats.putIfAbsent(seatId, true) == null;
    }

    public void unlock(Long seatId) {
        lockedSeats.remove(seatId);
    }
}

