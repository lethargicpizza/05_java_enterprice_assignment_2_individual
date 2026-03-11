package se.edugrade._5_java_enterprice_assignment_2_individual.service;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import se.edugrade._5_java_enterprice_assignment_2_individual.dto.MovieRequest;
import se.edugrade._5_java_enterprice_assignment_2_individual.dto.MovieResponse;
import se.edugrade._5_java_enterprice_assignment_2_individual.exception.MovieNotFoundException;
import se.edugrade._5_java_enterprice_assignment_2_individual.model.Movie;
import se.edugrade._5_java_enterprice_assignment_2_individual.repository.MovieRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MovieService {
    private static final Logger log = LoggerFactory.getLogger(MovieService.class);
    private final MovieRepository movieRepository;

    // CRUD-metoder!
    public Page<MovieResponse> findAll(Pageable pageable) {
        return movieRepository.findAll(pageable).map(UtilityService::toMovieResponse);
    }

    public MovieResponse findById(Long id) {
        return UtilityService.toMovieResponse(getMovieByIdOrThrow(id));
    }

    @Transactional
    public MovieResponse create(MovieRequest movieRequest) {
        Movie movie = new Movie(
                movieRequest.getTitle(),
                movieRequest.getDirector(),
                movieRequest.getGenre(),
                movieRequest.getRelease_year(),
                movieRequest.getDescription()
        );

        Movie saved = movieRepository.save(movie);
        log.info("Created movie: {} (id={})", saved.getTitle(), saved.getId());
        return UtilityService.toMovieResponse(saved);
    }

    @Transactional
    public MovieResponse update(Long id, MovieRequest movieRequest) {
        Movie movie = getMovieByIdOrThrow(id);
        movie.setTitle(movieRequest.getTitle());
        movie.setDirector(movieRequest.getDirector());
        movie.setGenre(movieRequest.getGenre());
        movie.setRelease_year(movieRequest.getRelease_year());
        movie.setDescription(movieRequest.getDescription());

        return UtilityService.toMovieResponse(getMovieByIdOrThrow(id));
    }

    @Transactional
    public void delete(Long id) {
        getMovieByIdOrThrow(id);
        movieRepository.deleteById(id);
        log.info("Movie with id " + id + " has been deleted");
    }

    public List<MovieResponse> search(String genre, String director) {
        if (genre != null) {
            return movieRepository.findByGenre(genre).stream()
                    .map(UtilityService::toMovieResponse).toList();
        }

        if (director != null) {
            return movieRepository.findByDirectorContainingIgnoreCase(director).stream()
                    .map(UtilityService::toMovieResponse).toList();
        }

        return movieRepository.findAll().stream().map(UtilityService::toMovieResponse).toList();
    }

    // Extra!
    public double getAverageRating(Long id) {
        getMovieByIdOrThrow(id);
        Double avg = movieRepository.findAverageRatingByMovieId(id);
        return avg != null ? avg : 0.0;
    }

    public List<MovieResponse> getTopRated(double minRating) {
        return movieRepository.findMoviesWithAverageRatingAtLeast(minRating).stream()
                .map(UtilityService::toMovieResponse).toList();
    }


    // Hjälp-metoder!
    private Movie getMovieByIdOrThrow(Long id) {
        return movieRepository.findById(id).orElseThrow(() -> {
            log.warn("Movie with id={} not found", id);
            return new MovieNotFoundException(id);
        });
    }
}
