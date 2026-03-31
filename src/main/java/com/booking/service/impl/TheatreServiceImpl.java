package com.booking.service.impl;

import com.booking.dto.TheatreRequest;
import com.booking.model.Theatre;
import com.booking.repository.TheatreRepository;
import com.booking.service.TheatreService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TheatreServiceImpl implements TheatreService {

    @Autowired
    private TheatreRepository theatreRepository;

    public Theatre createTheatre(TheatreRequest request) {

        Theatre theatre = new Theatre();
        theatre.setName(request.getName());
        theatre.setCity(request.getCity());
        theatre.setAddress(request.getAddress());

        return theatreRepository.save(theatre);
    }

    public List<Theatre> createBulkTheatres(List<TheatreRequest> requests) {

        List<Theatre> theatres = requests.stream().map(req -> {
            Theatre t = new Theatre();
            t.setName(req.getName());
            t.setCity(req.getCity());
            t.setAddress(req.getAddress());
            return t;
        }).toList();

        return theatreRepository.saveAll(theatres);
    }
}
