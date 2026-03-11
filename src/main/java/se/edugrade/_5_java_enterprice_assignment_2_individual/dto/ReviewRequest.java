package se.edugrade._5_java_enterprice_assignment_2_individual.dto;

import jakarta.validation.constraints.*;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ReviewRequest {
    @Min(1) @Max(5)
    private int rating;

    @NotBlank
    @Size(min = 3, max = 1000)
    private String comment;

    @NotBlank
    private String reviewer;
}
