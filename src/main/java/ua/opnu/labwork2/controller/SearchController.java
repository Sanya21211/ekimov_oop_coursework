package ua.opnu.labwork2.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/search")
public class SearchController {

    @GetMapping("/workouts")
    public String searchWorkouts(@RequestParam String query) {
        return "GET /search/workouts?query=" + query + " OK";
    }

    @GetMapping("/trainers")
    public String searchTrainers(@RequestParam String query) {
        return "GET /search/trainers?query=" + query + " OK";
    }

    @GetMapping("/members")
    public String searchMembers(@RequestParam String query) {
        return "GET /search/members?query=" + query + " OK";
    }
}