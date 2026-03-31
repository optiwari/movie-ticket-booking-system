package com.booking.controller;

import com.booking.dto.BulkMovieRequest;
import com.booking.model.Movie;
import com.booking.service.MovieService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/movies")
public class MovieController {

    @Autowired
    private MovieService movieService;

    @PostMapping("/bulk")
    public ResponseEntity<List<Movie>> createBulkMovies(
            @RequestBody BulkMovieRequest request) {

        List<Movie> movies = movieService.createBulkMovies(request);
        return ResponseEntity.ok(movies);
    }
}
