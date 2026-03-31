package com.booking.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class ShowResponse {
    private String theatreName;
    private List<ShowDTO> shows;

    public ShowResponse(String theatreName, List<ShowDTO> shows) {
        this.theatreName = theatreName;
        this.shows = shows;
    }
}
