package com.booking.service.impl;

import com.booking.dto.BulkMovieRequest;
import com.booking.model.Movie;
import com.booking.repository.MovieRepository;
import com.booking.service.MovieService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MovieServiceImpl implements MovieService {

    @Autowired
    private MovieRepository movieRepository;

    public List<Movie> createBulkMovies(BulkMovieRequest request) {

        List<Movie> movies = request.getMovies().stream()
                .map(req -> {
                    Movie movie = new Movie();
                    movie.setName(req.getName());
                    movie.setLanguage(req.getLanguage());
                    movie.setGenre(req.getGenre());
                    return movie;
                })
                .toList();

        return movieRepository.saveAll(movies);
    }
}
