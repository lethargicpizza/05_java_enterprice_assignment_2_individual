package se.edugrade._5_java_enterprice_assignment_2_individual.service;

import se.edugrade._5_java_enterprice_assignment_2_individual.dto.MovieResponse;
import se.edugrade._5_java_enterprice_assignment_2_individual.dto.ReviewResponse;
import se.edugrade._5_java_enterprice_assignment_2_individual.model.Movie;
import se.edugrade._5_java_enterprice_assignment_2_individual.model.Review;

import java.util.List;

public class UtilityService {

    protected static MovieResponse toMovieResponse(Movie movie) {
    return new MovieResponse(
            movie.getId(),
            movie.getTitle(),
            movie.getDirector(),
            movie.getGenre(),
            movie.getRelease_year(),
            movie.getDescription(),
            toReviewResponse(movie.getReviews())
    );
}

    protected static List<ReviewResponse> toReviewResponse(List<Review> reviews) {
        return reviews.stream()
                .map(review -> new ReviewResponse(
                        review.getId(),
                        review.getRating(),
                        review.getComment(),
                        review.getReviewer(),
                        review.getCreated_date(),
                        review.getMovie().getId()
                ))
                .toList();
    }
}
