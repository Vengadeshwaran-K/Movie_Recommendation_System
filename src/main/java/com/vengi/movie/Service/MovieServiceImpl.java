package com.vengi.movie.Service;

import com.vengi.movie.Dto.genreStatistics;
import com.vengi.movie.Entity.movies;
import com.vengi.movie.Respository.MovieRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MovieServiceImpl implements MovieService{

    private final MovieRepo movieRepo;

    public movies addMovie(movies movie) {
        return movieRepo.save(movie);
    }

    @Override
    public List<movies> getMovies() {
        return movieRepo.findAll();
    }

    public List<movies> getRecommendation(List<String> genres, int duration, int rating) {
        List<movies> movie= movieRepo.findByGenreInAndDurationLessThanEqualAndRatingGreaterThanEqual(genres,duration,rating);

        movie.sort(
                (a,b) -> {
                    if(a.getRating()!=b.getRating())
                        return Integer.compare(b.getRating(),a.getRating());
                    return Integer.compare(a.getDuration(),b.getDuration());
                }
        );
        return movie.subList(0,Math.min(5,movie.size()));
    }

    @Override
    public List<genreStatistics> getStatistics(List<String> genres) {
        return movieRepo.getgenrestatistics(genres);
    }
}
