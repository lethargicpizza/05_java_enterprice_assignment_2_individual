package se.edugrade._5_java_enterprice_assignment_2_individual.repository;

import lombok.AllArgsConstructor;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jpa.test.autoconfigure.TestEntityManager;
import org.springframework.test.context.TestPropertySource;
import se.edugrade._5_java_enterprice_assignment_2_individual.model.Movie;
import se.edugrade._5_java_enterprice_assignment_2_individual.model.Review;

import java.time.LocalDateTime;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
@TestPropertySource(properties = "spring.sql.init.mode=never")
public class MovieRepositoryTest {

    @Autowired
    private TestEntityManager entityManager;

    @Autowired
    private MovieRepository movieRepository;

    private Long horrorMovieId;
    private Long actionMovieId;

    @BeforeEach
    public void setup() {
        var horrorMovie = new Movie("Wolf Creek", "Greg McLean", "Horror", 2005, "N/A");
        horrorMovie.setId(horrorMovieId);
        horrorMovieId = entityManager.persist(horrorMovie).getId();

        var actionMovie = new Movie("Korpen flyger", "Hrafn Gunnlaugsson",  "Action", 1984, "N/A");
        actionMovie.setId(actionMovieId);
        actionMovieId = entityManager.persist(actionMovie).getId();

        entityManager.flush();
        entityManager.clear();
    }

    @Test
    @DisplayName("findByGenre returns movies matching the genre")
    void findByGenre_returnsMatchingBooks() {
        var result = movieRepository.findByGenre("Horror");

        assertThat(result).hasSize(1);
        assertThat(result.getFirst().getTitle()).isEqualTo("Wolf Creek");
    }

    @Test
    @DisplayName("findByGenre returns empty list when no match")
    void findByGenre_noMatch_returnsEmptyList() {
        var result = movieRepository.findByGenre("Science Fiction");

        assertThat(result).isEmpty();
    }

    @Test
    @DisplayName("findByDirectorContainingIgnoreCase finds partial, case-insensitive matches")
    void findByDirectorContainingIgnoreCase_partialMatch() {
        var result = movieRepository.findByDirectorContainingIgnoreCase("Greg");

        assertThat(result).hasSize(1);
        assertThat(result.getFirst().getDirector()).isEqualTo("Greg McLean");
    }

    @Test
    @DisplayName("findByDirectorContainingIgnoreCase returns empty for unknown director")
    void findByDirectorContainingIgnoreCase_noMatch_returnsEmpty() {
        var result = movieRepository.findByDirectorContainingIgnoreCase("N/A");

        assertThat(result).isEmpty();
    }

    @Test
    @DisplayName("findAverageRatingByMovieId calculates correct average")
    void findAverageRatingByMovieId_calculatesCorrectly() {
        addReview(horrorMovieId, 4);
        addReview(horrorMovieId, 5);

        var avg = movieRepository.findAverageRatingByMovieId(horrorMovieId);

        assertThat(avg).isEqualTo(4.5);
    }

    @Test
    @DisplayName("findAverageRatingByMovieId returns 0.0 for movie with no reviews")
    void findAverageRatingByMovieId_noReviews_returnsZero() {
        var avg = movieRepository.findAverageRatingByMovieId(horrorMovieId);

        assertThat(avg).isEqualTo(0.0);
    }

    private void addReview(Long movieId, int rating) {
        var movie = entityManager.find(Movie.class, movieId);
        var review = new Review(null, rating, "Test comment",
                "Tester", LocalDateTime.now(), movie);
        entityManager.persist(review);
        entityManager.flush();
        entityManager.clear();
    }
}
