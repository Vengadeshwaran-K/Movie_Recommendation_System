package com.vengi.movie.Dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class genreStatistics {

    private String genre;
    private Long movieCount;
    private Double avgDuration;
    private Double avgRating;
}
