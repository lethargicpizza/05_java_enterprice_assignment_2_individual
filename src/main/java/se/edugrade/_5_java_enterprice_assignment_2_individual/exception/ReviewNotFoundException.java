package se.edugrade._5_java_enterprice_assignment_2_individual.exception;

public class ReviewNotFoundException extends RuntimeException {
    public ReviewNotFoundException(Long id) {
        super("Review with id " + id + " was not found");
    }
}
