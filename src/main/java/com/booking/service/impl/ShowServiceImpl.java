package com.booking.service.impl;

import com.booking.dto.BulkShowRequest;
import com.booking.dto.ShowDTO;
import com.booking.dto.ShowResponse;
import com.booking.model.Movie;
import com.booking.model.Screen;
import com.booking.model.Show;
import com.booking.repository.MovieRepository;
import com.booking.repository.ScreenRepository;
import com.booking.repository.ShowRepository;
import com.booking.service.ShowService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class ShowServiceImpl implements ShowService {

    @Autowired
    private ShowRepository showRepository;

    @Autowired
    private MovieRepository movieRepository;

    @Autowired
    private ScreenRepository screenRepository;

    public List<ShowResponse> browseShows(Long movieId, String city, LocalDate date) {

        List<Show> shows = showRepository.findShows(movieId, city, date);

        Map<String, List<ShowDTO>> grouped = new HashMap<>();

        for (Show show : shows) {
            String theatreName = show.getScreen().getTheatre().getName();

            grouped.putIfAbsent(theatreName, new ArrayList<>());

            grouped.get(theatreName).add(
                    new ShowDTO(
                            show.getId(),
                            show.getShowTime(),
                            show.getPrice()
                    )
            );
        }

        return grouped.entrySet().stream()
                .map(e -> new ShowResponse(e.getKey(), e.getValue()))
                .toList();
    }

    public List<Show> createBulkShows(BulkShowRequest request) {

        Movie movie = movieRepository.findById(request.getMovieId())
                .orElseThrow(() -> new RuntimeException("Movie not found"));

        Screen screen = screenRepository.findById(request.getScreenId())
                .orElseThrow(() -> new RuntimeException("Screen not found"));

        List<Show> shows = request.getShows().stream()
                .map(s -> {
                    Show show = new Show();
                    show.setMovie(movie);
                    show.setScreen(screen);
                    show.setShowDate(request.getShowDate());
                    show.setShowTime(s.getShowTime());
                    show.setPrice(s.getPrice());
                    return show;
                })
                .toList();

        return showRepository.saveAll(shows);
    }
}

