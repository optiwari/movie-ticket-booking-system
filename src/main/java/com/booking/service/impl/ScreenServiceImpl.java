package com.booking.service.impl;

import com.booking.dto.ScreenRequest;
import com.booking.model.Screen;
import com.booking.model.Theatre;
import com.booking.repository.ScreenRepository;
import com.booking.repository.TheatreRepository;
import com.booking.service.ScreenService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ScreenServiceImpl implements ScreenService {
    @Autowired
    private ScreenRepository screenRepository;

    @Autowired
    private TheatreRepository theatreRepository;

    public Screen createScreen(ScreenRequest request) {

        Theatre theatre = theatreRepository.findById(request.getTheatreId())
                .orElseThrow(() -> new RuntimeException("Theatre not found"));

        Screen screen = new Screen();
        screen.setName(request.getName());
        screen.setTheatre(theatre);

        return screenRepository.save(screen);
    }

    public List<Screen> createBulkScreens(List<ScreenRequest> requests) {

        List<Screen> screens = new ArrayList<>();

        for (ScreenRequest request : requests) {
            Theatre theatre = theatreRepository.findById(request.getTheatreId())
                    .orElseThrow(() -> new RuntimeException("Theatre not found"));

            Screen screen = new Screen();
            screen.setName(request.getName());
            screen.setTheatre(theatre);

            screens.add(screen);
        }

        return screenRepository.saveAll(screens);
    }
}
