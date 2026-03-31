package com.booking.controller;

import com.booking.dto.ScreenRequest;
import com.booking.model.Screen;
import com.booking.service.ScreenService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/screens")
public class ScreenController {

    @Autowired
    private ScreenService screenService;

    @PostMapping
    public ResponseEntity<Screen> createScreen(@RequestBody ScreenRequest request) {
        Screen screen = screenService.createScreen(request);
        return ResponseEntity.ok(screen);
    }

    @PostMapping("/bulk")
    public ResponseEntity<List<Screen>> createBulkScreens(
            @RequestBody List<ScreenRequest> requests) {

        List<Screen> screens = screenService.createBulkScreens(requests);
        return ResponseEntity.ok(screens);
    }
}
