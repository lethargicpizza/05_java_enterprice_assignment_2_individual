package se.edugrade._5_java_enterprice_assignment_2_individual.exception;

public class MovieNotFoundException extends RuntimeException {
    public MovieNotFoundException(Long id) {
        super("Movie with id " + id + " was not found");
    }
}
