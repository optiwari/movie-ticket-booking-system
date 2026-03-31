package com.booking.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class MovieRequest {
    private String name;
    private String language;
    private String genre;
    private Integer duration;
}
