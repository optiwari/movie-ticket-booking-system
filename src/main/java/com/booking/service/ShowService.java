package com.booking.service;

import com.booking.dto.BulkShowRequest;
import com.booking.dto.ShowResponse;
import com.booking.model.Show;

import java.time.LocalDate;
import java.util.List;

public interface ShowService {
    List<ShowResponse> browseShows(Long movieId, String city, LocalDate date);

    List<Show> createBulkShows(BulkShowRequest request);
}

