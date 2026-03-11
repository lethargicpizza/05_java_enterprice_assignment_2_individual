package se.edugrade._5_java_enterprice_assignment_2_individual.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import se.edugrade._5_java_enterprice_assignment_2_individual.dto.MovieRequest;
import se.edugrade._5_java_enterprice_assignment_2_individual.dto.MovieResponse;
import se.edugrade._5_java_enterprice_assignment_2_individual.service.MovieService;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/movies")
@RequiredArgsConstructor
public class MovieController {

    private final MovieService movieService;

    @GetMapping
    public ResponseEntity<Page<MovieResponse>> findAll(Pageable pageable) {
        return ResponseEntity.ok(movieService.findAll(pageable));
    }

    @GetMapping("/{id}")
    public ResponseEntity<MovieResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(movieService.findById(id));
    }

    @PostMapping
    public ResponseEntity<MovieResponse> create(@RequestBody @Valid MovieRequest movieRequest) {
        return ResponseEntity.status(HttpStatus.CREATED).body(movieService.create(movieRequest));
    }

    @PutMapping("/{id}")
    public ResponseEntity<MovieResponse> update(@PathVariable Long id,
                                                @RequestBody @Valid MovieRequest movieRequest) {
        return ResponseEntity.ok(movieService.update(id, movieRequest));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        movieService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/search")
    public ResponseEntity<List<MovieResponse>> search(
            @RequestParam(required = false) String genre,
            @RequestParam(required = false) String director) {
        return ResponseEntity.ok(movieService.search(genre, director));
    }

    @GetMapping("/{id}/average-rating")
    public ResponseEntity<Map<String, Double>> getAverageRating(@PathVariable Long id) {
        return ResponseEntity.ok(Map.of("averageRating", movieService.getAverageRating(id)));
    }

    @GetMapping("/top-rated")
    public ResponseEntity<List<MovieResponse>> getTopRated(
            @RequestParam(defaultValue = "4.0") double minRating) {
        return ResponseEntity.ok(movieService.getTopRated(minRating));
    }
}
