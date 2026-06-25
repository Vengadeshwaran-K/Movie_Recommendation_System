package com.vengi.movie.Controller;

import com.vengi.movie.Dto.genreStatistics;
import com.vengi.movie.Entity.movies;
import com.vengi.movie.Respository.MovieRepo;
import com.vengi.movie.Service.MovieService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/movies")
public class MovieController {

    private final MovieService movieService;

    @PostMapping("/create")
    public movies createMovie(@RequestBody movies movie){
        return movieService.addMovie(movie);
    }

    @GetMapping("/getAll")
    public List<movies> getMovies(){
        return movieService.getMovies();
    }

    @GetMapping("/recommend")
    public List<movies> getByRecommendation(@RequestParam List<String> genres,
                                            @RequestParam int duration,
                                            @RequestParam int rating){
        return movieService.getRecommendation(genres,duration,rating);
    }

    @GetMapping("/statistics")
    public List<genreStatistics> getstat(@RequestParam List<String> genres){
        return movieService.getStatistics(genres);
    }
}
