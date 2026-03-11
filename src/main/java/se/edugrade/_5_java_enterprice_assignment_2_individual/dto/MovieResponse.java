package se.edugrade._5_java_enterprice_assignment_2_individual.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import se.edugrade._5_java_enterprice_assignment_2_individual.model.Review;

import java.util.ArrayList;
import java.util.List;

@Data
@AllArgsConstructor
public class MovieResponse {
    private Long id;
    private String title;
    private String director;
    private String genre;
    private int release_year;
    private String description;
    private List<ReviewResponse> reviewResponses = new ArrayList<>();
}