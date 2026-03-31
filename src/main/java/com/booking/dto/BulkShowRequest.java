package com.booking.dto;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.util.List;

@Getter
@Setter
public class BulkShowRequest {

    private Long movieId;
    private Long screenId;
    private LocalDate showDate;

    private List<ShowTimeRequest> shows;
}
