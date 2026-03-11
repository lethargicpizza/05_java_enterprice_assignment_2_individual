package se.edugrade._5_java_enterprice_assignment_2_individual.service;

import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import se.edugrade._5_java_enterprice_assignment_2_individual.repository.MovieRepository;

@Service
@RequiredArgsConstructor
public class MovieService {
    private static final Logger log = LoggerFactory.getLogger(MovieService.class);
    private final MovieRepository movieRepository;
}
