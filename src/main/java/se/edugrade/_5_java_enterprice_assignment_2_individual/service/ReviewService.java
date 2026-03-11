package se.edugrade._5_java_enterprice_assignment_2_individual.service;

import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import se.edugrade._5_java_enterprice_assignment_2_individual.repository.MovieRepository;
import se.edugrade._5_java_enterprice_assignment_2_individual.repository.ReviewRepository;

@Service
@RequiredArgsConstructor
public class ReviewService {
    private static final Logger log = LoggerFactory.getLogger(ReviewService.class);
    private final ReviewRepository reviewRepository;
    private final MovieRepository movieRepository;
}
