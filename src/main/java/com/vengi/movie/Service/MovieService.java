package com.vengi.movie.Service;

import com.vengi.movie.Dto.genreStatistics;
import com.vengi.movie.Entity.movies;
import java.util.List;

public interface MovieService {

    public movies addMovie(movies movie);

    public List<movies> getMovies();

    public List<movies> getRecommendation(List<String> genres, int duration, int rating);

    public List<genreStatistics> getStatistics(List<String> genres);
}
