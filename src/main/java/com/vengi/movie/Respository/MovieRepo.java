package com.vengi.movie.Respository;

import com.vengi.movie.Dto.genreStatistics;
import com.vengi.movie.Entity.movies;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface MovieRepo extends JpaRepository<movies,Integer> {

    public List<movies> findByGenreInAndDurationLessThanEqualAndRatingGreaterThanEqual(List<String> genres,int duration,int rating);

    @Query("""       
            select new com.vengi.movie.Dto.genreStatistics(
            m.genre,
            count(m),
            avg(m.duration),
            avg(m.rating)
            )
            from movies m
            where m.genre IN :genres
            GROUP BY m.genre
            """)
    List<genreStatistics> getgenrestatistics(@Param("genres") List<String> genres);
}
