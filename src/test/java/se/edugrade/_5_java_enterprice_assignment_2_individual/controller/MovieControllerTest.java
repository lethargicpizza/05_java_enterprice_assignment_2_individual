package se.edugrade._5_java_enterprice_assignment_2_individual.controller;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import se.edugrade._5_java_enterprice_assignment_2_individual.dto.MovieResponse;
import se.edugrade._5_java_enterprice_assignment_2_individual.exception.MovieNotFoundException;
import se.edugrade._5_java_enterprice_assignment_2_individual.service.MovieService;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.List;

@WebMvcTest(MovieController.class)
class MovieControllerTest  {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    MovieService movieService;

    @Test
    @DisplayName("GET /movies returns 200 with page results")
    public void getMoviesReturns200WithPageResults() throws Exception {
        var response = createMovieResponse(1L, "Psycho", "Alfred Hitchcock", "Horror", 1960);
        when(movieService.findAll(any(Pageable.class)))
                .thenReturn(new PageImpl<>(List.of(response)));

        mockMvc.perform(get("/movies"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content[0].title").value("Psycho"))
                .andExpect(jsonPath("$.content[0].director").value("Alfred Hitchcock"));
    }

    @Test
    @DisplayName("GET /movies/{id} returns 200 for existing book")
    void getById_existingMovie_returns200() throws Exception {
        var response = createMovieResponse(1L, "Psycho", "Alfred Hitchcock", "Horror", 1960);
        when(movieService.findById(1L)).thenReturn(response);

        mockMvc.perform(get("/movies/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.title").value("Psycho"))
                .andExpect(jsonPath("$.id").value(1));
    }

    @Test
    @DisplayName("GET /movies/{id} returns 404 for missing book")
    void getById_nonExistent_returns404() throws Exception {
        when(movieService.findById(999L)).thenThrow(new MovieNotFoundException(999L));

        mockMvc.perform(get("/movies/999"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status").value(404))
                .andExpect(jsonPath("$.message").value("Movie with id 999 was not found"));
    }

    @Test
    @DisplayName("POST /books returns 201 with valid request")
    void create_validRequest_returns201() throws Exception {
        var response = createMovieResponse(1L, "New Movie", "New Director", "New Genre", 1960);
        when(movieService.create(any())).thenReturn(response);

        mockMvc.perform(post("/movies")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                    "title": "New Movie",
                                    "director": "New Director",
                                    "genre": "New Genre",
                                    "release_year": 1960,
                                    "description": "Description"
                                }
                                """))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.title").value("New Movie"));
    }

    @Test
    @DisplayName("POST /movies returns 400 when title is blank")
    void create_missingTitle_returns400() throws Exception {
        mockMvc.perform(post("/movies")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                    "title": "",
                                    "director": "Alfred Hitchcock",
                                    "genre": "Horror",
                                    "release_year": 1960,
                                    "description": "N/A"
                                }
                                """))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value(400));
    }

    @Test
    @DisplayName("POST /movies returns 400 when release_year exceeds 2100")
    void create_yearTooHigh_returns400() throws Exception {
        mockMvc.perform(post("/movies")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                    "title": "Future Movie",
                                    "director": "Director",
                                    "genre": "Sci-Fi",
                                    "release_year": 2200
                                }
                                """))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value(400));
    }

    @Test
    @DisplayName("PUT /movies/{id} returns 200 for existing movie")
    void update_existingMovie_returns200() throws Exception {
        var response = createMovieResponse(1L, "Updated", "Director", "Genre", 1960);
        when(movieService.update(eq(1L), any())).thenReturn(response);

        mockMvc.perform(put("/movies/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                    "title": "Updated",
                                    "director": "Director",
                                    "genre": "Genre",
                                    "release_year": 2024
                                }
                                """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.title").value("Updated"));
    }

    @Test
    @DisplayName("PUT /movies/{id} returns 404 for missing movie")
    void update_nonExistent_returns404() throws Exception {
        when(movieService.update(eq(999L), any()))
                .thenThrow(new MovieNotFoundException(999L));

        mockMvc.perform(put("/movies/999")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                    "title": "Title",
                                    "director": "Director",
                                    "genre": "Genre",
                                    "release_year": 2024
                                }
                                """))
                .andExpect(status().isNotFound());
    }

    @Test
    @DisplayName("DELETE /movies/{id} returns 204 No Content")
    void delete_existingMovie_returns204() throws Exception {
        mockMvc.perform(delete("/movies/1"))
                .andExpect(status().isNoContent());
    }

    @Test
    @DisplayName("GET /movies/search?genre=Horror returns matching movies")
    void search_byGenre_returns200() throws Exception {
        var response = createMovieResponse(1L, "Psycho", "Alfred Hitchcock", "Horror", 1960);
        when(movieService.search("Horror", null)).thenReturn(List.of(response));

        mockMvc.perform(get("/movies/search").param("genre", "Horror"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].title").value("Psycho"));
    }

    @Test
    @DisplayName("GET /movies/{id}/average-rating returns rating map")
    void getAverageRating_returns200WithMap() throws Exception {
        when(movieService.getAverageRating(1L)).thenReturn(4.5);

        mockMvc.perform(get("/movies/1/average-rating"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.averageRating").value(4.5));
    }

    @Test
    @DisplayName("GET /movies/top-rated returns filtered list")
    void getTopRated_returns200() throws Exception {
        var response = createMovieResponse(1L, "Psycho", "Alfred Hitchcock", "Horror", 1960);
        when(movieService.getTopRated(4.0)).thenReturn(List.of(response));

        mockMvc.perform(get("/movies/top-rated").param("minRating", "4.0"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].title").value("Psycho"));
    }

    private MovieResponse createMovieResponse(Long id, String title, String director, String genre, int release_year) {
        return new MovieResponse(id, title, director, genre, release_year,
                "Description", List.of());
    }
}
