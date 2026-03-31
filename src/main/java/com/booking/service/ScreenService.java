package com.booking.service;

import com.booking.dto.ScreenRequest;
import com.booking.model.Screen;

import java.util.List;

public interface ScreenService {
    Screen createScreen(ScreenRequest request);
    List<Screen> createBulkScreens(List<ScreenRequest> requests);
}
