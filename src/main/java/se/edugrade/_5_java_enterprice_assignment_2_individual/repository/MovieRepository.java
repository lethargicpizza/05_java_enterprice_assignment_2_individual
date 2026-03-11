package se.edugrade._5_java_enterprice_assignment_2_individual.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import se.edugrade._5_java_enterprice_assignment_2_individual.model.Movie;

public interface MovieRepository extends JpaRepository<Movie, Long> {
}
