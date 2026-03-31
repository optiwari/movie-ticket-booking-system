package com.booking.controller;

import com.booking.dto.TheatreRequest;
import com.booking.model.Theatre;
import com.booking.service.TheatreService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/theatres")
public class TheatreController {

    @Autowired
    private TheatreService theatreService;

    @PostMapping
    public ResponseEntity<Theatre> createTheatre(
            @RequestBody TheatreRequest request) {

        Theatre theatre = theatreService.createTheatre(request);
        return ResponseEntity.ok(theatre);
    }

    @PostMapping("/bulk")
    public ResponseEntity<List<Theatre>> createBulkTheatres(
            @RequestBody List<TheatreRequest> requests) {

        List<Theatre> theatres = theatreService.createBulkTheatres(requests);
        return ResponseEntity.ok(theatres);
    }
}