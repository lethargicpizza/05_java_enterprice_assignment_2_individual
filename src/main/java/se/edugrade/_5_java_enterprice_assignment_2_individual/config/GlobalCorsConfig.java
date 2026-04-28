package se.edugrade._5_java_enterprice_assignment_2_individual.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class GlobalCorsConfig {

    @Bean
    public WebMvcConfigurer corsConfigurer() {
        return new WebMvcConfigurer() {
            @Override
            public void addCorsMappings(CorsRegistry registry) {
                registry.addMapping("/**")
                        .allowedOrigins("http://127.0.0.1:5500",
                                "http://localhost:5500",
                                "https://zero5-java-enterprice-assignment-2.onrender.com",
                                "https://zero5-java-enterprice-assignment-2-t4lj.onrender.com")
                        .allowedMethods("*");
            }
        };
    }
}
