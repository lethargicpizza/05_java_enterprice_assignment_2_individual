package se.edugrade._5_java_enterprice_assignment_2_individual.integration;

import jakarta.transaction.Transactional;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.jdbc.Sql;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
@Transactional
@Sql(scripts = "/test-data.sql", executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
public class MovieReviewIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    @DisplayName("Create movie with invalid data returns 400")
    void createMovie_invalidData_returns400() throws Exception {
        mockMvc.perform(post("/movies")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                    "title": "",
                                    "director": "",
                                    "genre": "",
                                    "release_year": 0
                                }
                                """))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value(400));
    }

    @Test
    @DisplayName("Create and retrieve a movie - full round-trip")
    void createAndRetrieveMovie() throws Exception {
        // Create delen där vi skickar in data till apiet motsvara det vi gör i swagger eller generated-requests.http
        var result = mockMvc.perform(post("/movies")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                    "title": "On the beach",
                                    "director": "Stanley Kramer",
                                    "genre": "Dystopia",
                                    "release_year": 1959,
                                    "description": "N/A"
                                }
                                """))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").exists())
                .andReturn();

        // plocka ut json kroppen ur svaret från apiet
        var body = result.getResponse().getContentAsString();
        // plocka ut id från svarskroppen
        var id = com.jayway.jsonpath.JsonPath.read(body, "$.id");

        // använd id för att hämta den precis skapade entiteten i databasen
        mockMvc.perform(get("/movies/" + id))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.title").value("On the beach"))
                .andExpect(jsonPath("$.director").value("Stanley Kramer"));
    }



    @Test
    @DisplayName("Update movie persists changes correctly")
    void updateMovie_changesPersistedCorrectly() throws Exception {
        // Uppdatering
        mockMvc.perform(put("/movies/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                    "title": "(Updated)",
                                    "director": "(Updated)",
                                    "genre": "(Updated)",
                                    "release_year": 2008,
                                    "description": "Updated description"
                                }
                                """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.title").value("(Updated)"))
                .andExpect(jsonPath("$.genre").value("(Updated)"));

        // Verifiering på uppdateringen
        mockMvc.perform(get("/movies/1"))
                .andExpect(jsonPath("$.title").value("(Updated)"));
    }

    @Test
    @DisplayName("Average rating is calculated correctly from reviews")
    void averageRating_calculatedCorrectly() throws Exception {
        // Movie 1 has reviews with ratings 5 and 4 -> average 4.5
        mockMvc.perform(get("/movies/1/average-rating"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.averageRating").value(4.5));
    }

    @Test
    @DisplayName("Delete movie removes it from database")
    void deleteMovie_removesFromDatabase() throws Exception {
        mockMvc.perform(delete("/movies/3"))
                .andExpect(status().isNoContent());

        mockMvc.perform(get("/movies/33"))
                .andExpect(status().isNotFound());
    }


}
