package se.edugrade._5_java_enterprice_assignment_2_individual.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AliveController {

    @GetMapping
    public String alive() {return "Server is alive and running!";}
}
