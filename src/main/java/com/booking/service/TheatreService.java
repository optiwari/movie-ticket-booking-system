package com.booking.service;

import com.booking.dto.TheatreRequest;
import com.booking.model.Theatre;

import java.util.List;

public interface TheatreService {
    Theatre createTheatre(TheatreRequest request);
    List<Theatre> createBulkTheatres(List<TheatreRequest> requests);
}
