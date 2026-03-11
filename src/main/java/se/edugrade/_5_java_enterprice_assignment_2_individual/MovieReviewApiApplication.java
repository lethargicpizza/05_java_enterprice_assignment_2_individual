package se.edugrade._5_java_enterprice_assignment_2_individual;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.persistence.autoconfigure.EntityScan;

@SpringBootApplication
public class MovieReviewApiApplication {
    public static void main(String[] args) {
        SpringApplication.run(MovieReviewApiApplication.class, args);
    }
}
