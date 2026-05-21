package ua.opnu.labwork2.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/analytics")
public class AnalyticsController {

    @GetMapping("/workouts/count")
    public String workoutsCount() {
        return "GET /analytics/workouts/count OK";
    }

    @GetMapping("/members/count")
    public String membersCount() {
        return "GET /analytics/members/count OK";
    }

    @GetMapping("/workouts/active")
    public String activeWorkouts() {
        return "GET /analytics/workouts/active OK";
    }

    @GetMapping("/workouts/by-type")
    public String workoutsByType() {
        return "GET /analytics/workouts/by-type OK";
    }

    @GetMapping("/trainers/popular")
    public String popularTrainers() {
        return "GET /analytics/trainers/popular OK";
    }
}