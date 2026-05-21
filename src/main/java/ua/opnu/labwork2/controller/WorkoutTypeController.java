package ua.opnu.labwork2.controller;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ua.opnu.labwork2.dto.*;
import ua.opnu.labwork2.model.WorkoutType;
import ua.opnu.labwork2.service.WorkoutTypeService;
import java.util.List;

@RestController
@RequestMapping("/workout-types")
public class WorkoutTypeController {

    private final WorkoutTypeService workoutTypeService;
    public WorkoutTypeController(WorkoutTypeService workoutTypeService) { this.workoutTypeService = workoutTypeService; }

    @PostMapping
    public ResponseEntity<WorkoutTypeResponse> createWorkoutType(@Valid @RequestBody WorkoutTypeCreateRequest request) {
        WorkoutType wt = new WorkoutType();
        wt.setName(request.name());
        wt.setDescription(request.description());
        return ResponseEntity.ok(mapToResponse(workoutTypeService.save(wt)));
    }

    @GetMapping
    public List<WorkoutTypeResponse> getAllWorkoutTypes() {
        return workoutTypeService.getAll().stream().map(this::mapToResponse).toList();
    }

    @GetMapping("/{id}")
    public ResponseEntity<WorkoutTypeResponse> getWorkoutTypeById(@PathVariable Long id) {
        return ResponseEntity.ok(mapToResponse(workoutTypeService.getById(id)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteWorkoutType(@PathVariable Long id) {
        workoutTypeService.delete(id);
        return ResponseEntity.ok("Workout type deleted");
    }

    private WorkoutTypeResponse mapToResponse(WorkoutType wt) {
        return new WorkoutTypeResponse(wt.getId(), wt.getName(), wt.getDescription());
    }
}