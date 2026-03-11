package se.edugrade._5_java_enterprice_assignment_2_individual.model;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Movie {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    private String title;

    @NotBlank
    private String director;

    @NotBlank
    private String genre;

    @Min(1888)
    @Max(2100)
    private Integer release_year;

    private String description;

    @OneToMany(mappedBy="movie", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference
    private List<Review> reviews = new ArrayList<>();

    public Movie(String title, String director, String genre, Integer release_year, String description, List<Review> reviews) {
        this.title = title;
        this.director = director;
        this.genre = genre;
        this.release_year = release_year;
        this.description = description;
        this.reviews = reviews;
    }
}
