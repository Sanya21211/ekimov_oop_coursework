package ua.opnu.labwork2.controller;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ua.opnu.labwork2.dto.*;
import ua.opnu.labwork2.model.Workout;
import ua.opnu.labwork2.model.Member;
import ua.opnu.labwork2.model.Trainer;
import ua.opnu.labwork2.service.WorkoutService;
import java.util.List;

@RestController
@RequestMapping("/workouts")
public class WorkoutController {
    private final WorkoutService workoutService;
    public WorkoutController(WorkoutService workoutService) { this.workoutService = workoutService; }

    @GetMapping
    public List<WorkoutResponse> getAll() {
        return workoutService.getAll().stream().map(this::mapToResponse).toList();
    }

    @PostMapping
    public ResponseEntity<WorkoutResponse> create(@Valid @RequestBody WorkoutCreateRequest request) {
        Workout w = new Workout();
        w.setTitle(request.title());
        w.setDescription(request.description());
        w.setDate(request.date());
        w.setDurationMinutes(request.durationMinutes());

        Trainer trainer = new Trainer(); trainer.setId(request.trainerId());
        w.setTrainer(trainer);

        return ResponseEntity.ok(mapToResponse(workoutService.save(w)));
    }

    @GetMapping("/{id}/members")
    public ResponseEntity<List<Member>> getWorkoutMembers(@PathVariable Long id) {
        return ResponseEntity.ok(workoutService.getById(id).getMembers());
    }

    private WorkoutResponse mapToResponse(Workout w) {
        return new WorkoutResponse(w.getId(), w.getTitle(), w.getDescription(), w.getDate(), w.getDurationMinutes());
    }
}