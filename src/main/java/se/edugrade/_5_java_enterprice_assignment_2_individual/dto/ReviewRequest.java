package se.edugrade._5_java_enterprice_assignment_2_individual.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ReviewRequest {
    @Min(1) @Max(5)
    private int rating;

    @NotBlank
    private String comment;

    @NotBlank
    private String reviewer;

    @NotBlank
    private LocalDateTime created_date;
}
