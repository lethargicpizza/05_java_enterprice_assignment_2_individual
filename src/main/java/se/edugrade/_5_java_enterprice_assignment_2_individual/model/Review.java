package se.edugrade._5_java_enterprice_assignment_2_individual.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Review {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Min(1) @Max(5)
    private int rating;

    @NotBlank
    private String comment;

    @NotBlank
    private String reviewer;

    @NotBlank
    private LocalDateTime created_date;

    @ManyToOne
    @JoinColumn(name="movie_id")
    @JsonBackReference
    private Movie movie;
}
