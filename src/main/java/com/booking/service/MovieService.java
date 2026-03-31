package com.booking.service;

import com.booking.dto.BulkMovieRequest;
import com.booking.model.Movie;

import java.util.List;

public interface MovieService {
    List<Movie> createBulkMovies(BulkMovieRequest request);
}
