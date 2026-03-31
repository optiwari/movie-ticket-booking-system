package com.booking.controller;

import com.booking.dto.BulkShowRequest;
import com.booking.dto.ShowResponse;
import com.booking.model.Show;
import com.booking.service.ShowService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("api/v1/shows")
public class ShowController {

    private final ShowService showService;

    @GetMapping
    public List<ShowResponse> browse(
            @RequestParam Long movieId,
            @RequestParam String city,
            @RequestParam String date) {

        List<ShowResponse> showList = showService.browseShows(
                movieId,
                city,
                LocalDate.parse(date));
        return showList;
    }

    @PostMapping("/bulk")
    public ResponseEntity<List<Show>> createBulkShows(
            @RequestBody BulkShowRequest request) {

        List<Show> shows = showService.createBulkShows(request);
        return ResponseEntity.ok(shows);
    }
}
