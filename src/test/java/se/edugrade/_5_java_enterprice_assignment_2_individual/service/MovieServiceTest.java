package se.edugrade._5_java_enterprice_assignment_2_individual.service;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import se.edugrade._5_java_enterprice_assignment_2_individual.dto.MovieRequest;
import se.edugrade._5_java_enterprice_assignment_2_individual.exception.MovieNotFoundException;
import se.edugrade._5_java_enterprice_assignment_2_individual.model.Movie;
import se.edugrade._5_java_enterprice_assignment_2_individual.repository.MovieRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class MovieServiceTest {

    @Mock
    MovieRepository movieRepository;

    @InjectMocks
    MovieService movieService;

    private static final Long MOVIE_ID = 1L;
    private static final String MOVIE_TITLE = "Frenzy";
    private static final String MOVIE_DIRECTOR = "Alfred Hitchcock";

    @Test
    @DisplayName("findAll returns a page of MovieResponse DTOs")
    void findAll_returnsPagedResults() {
        var movie = createMovie(MOVIE_ID, MOVIE_TITLE, MOVIE_DIRECTOR);
        var page = new PageImpl<>(List.of(movie));
        when(movieRepository.findAll(any(PageRequest.class))).thenReturn(page);

        var result = movieService.findAll(PageRequest.of(0, 10));

        assertThat(result.getContent()).hasSize(1);
        assertThat(result.getContent().getFirst().getTitle()).isEqualTo("Frenzy");
    }

    @Test
    @DisplayName("findById returns MovieResponse for existing movie")
    void findById_existingMovie_returnsResponse() {
        var movie = createMovie(MOVIE_ID, MOVIE_TITLE, MOVIE_DIRECTOR);
        when(movieRepository.findById(MOVIE_ID)).thenReturn(Optional.of(movie));

        var result = movieService.findById(MOVIE_ID);

        assertThat(result.getTitle()).isEqualTo(MOVIE_TITLE);
        assertThat(result.getDirector()).isEqualTo(MOVIE_DIRECTOR);
    }

    @Test
    @DisplayName("findById throws MovieNotFoundException for missing ID")
    void findById_nonExistent_throwsMovieNotFoundException() {
        when(movieRepository.findById(999L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> movieService.findById(999L))
                .isInstanceOf(MovieNotFoundException.class)
                .hasMessageContaining("999");
    }

    @Test
    @DisplayName("Create saves a new movie and returns MovieResponse")
    void create_savesAndReturnsResponse() {
        var request = createMovieRequest("New Book", "New Author", "Fiction", 2024);
        var saved = createMovie(1L, "New Book", "New Author");
        when(movieRepository.save(any(Movie.class))).thenReturn(saved);

        var result = movieService.create(request);

        assertThat(result.getId()).isEqualTo(1L);
        assertThat(result.getTitle()).isEqualTo("New Book");

        var captor = ArgumentCaptor.forClass(Movie.class);
        verify(movieRepository).save(captor.capture());
        assertThat(captor.getValue().getTitle()).isEqualTo("New Book");
    }

    @Test
    @DisplayName("Delete calls deleteById for existing movie")
    void delete_existingMovie_callsDeleteById() {
        var movie = createMovie(1L, "Title", "Director");
        when(movieRepository.findById(1L)).thenReturn(Optional.of(movie));

        movieService.delete(1L);

        verify(movieRepository).deleteById(1L);
    }

    @Test
    @DisplayName("Delete throws MovieNotFoundException for missing ID")
    void delete_nonExistent_throwsMovieNotFoundException() {
        when(movieRepository.findById(999L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> movieService.delete(999L))
                .isInstanceOf(MovieNotFoundException.class);
    }


    private Movie createMovie(Long id, String title, String director) {
        var movie = new Movie(title, director, "Thriller", 1976, "N/A");
        movie.setId(id);
        movie.setReviews(new ArrayList<>());
        return movie;
    }

    private MovieRequest createMovieRequest(String title, String director,
                                           String genre, int release_year) {
        var request = new MovieRequest();
        request.setTitle(title);
        request.setDirector(director);
        request.setGenre(genre);
        request.setRelease_year(release_year);
        request.setDescription("A test book");
        return request;
    }
}
