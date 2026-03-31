package com.booking.service;

public interface SeatLockService {

    boolean lock(Long id);

    void unlock(Long seatId);
}
