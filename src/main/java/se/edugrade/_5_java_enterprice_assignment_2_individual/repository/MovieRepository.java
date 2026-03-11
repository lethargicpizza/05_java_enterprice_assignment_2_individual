package se.edugrade._5_java_enterprice_assignment_2_individual.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import se.edugrade._5_java_enterprice_assignment_2_individual.model.Movie;

import java.util.List;

public interface MovieRepository extends JpaRepository<Movie, Long> {
    List<Movie> findByGenre(String genre);
    List<Movie> findByDirectorContainingIgnoreCase(String author);

    @Query("SELECT COALESCE(AVG(r.rating), 0.0) FROM Review r WHERE r.movie.id = :movieId")
    Double findAverageRatingByMovieId(@Param("movieId") Long movieId);

    @Query("SELECT m FROM Movie m JOIN m.reviews r GROUP BY m HAVING AVG(r.rating) >= :minRating")
    List<Movie> findMoviesWithAverageRatingAtLeast(@Param("minRating") double minRating);
}
