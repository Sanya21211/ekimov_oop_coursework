package ua.opnu.labwork2.controller;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ua.opnu.labwork2.dto.*;
import ua.opnu.labwork2.model.Trainer;
import ua.opnu.labwork2.model.Workout;
import ua.opnu.labwork2.service.TrainerService;
import java.util.List;

@RestController
@RequestMapping("/trainers")
public class TrainerController {

    private final TrainerService trainerService;
    public TrainerController(TrainerService trainerService) { this.trainerService = trainerService; }

    @PostMapping
    public ResponseEntity<TrainerResponse> createTrainer(@Valid @RequestBody TrainerCreateRequest request) {
        Trainer trainer = new Trainer();
        trainer.setFirstName(request.firstName());
        trainer.setLastName(request.lastName());
        trainer.setSpecialization(request.specialization());
        trainer.setEmail(request.email());

        Trainer saved = trainerService.save(trainer);
        return ResponseEntity.ok(mapToResponse(saved));
    }

    @GetMapping
    public List<TrainerResponse> getAllTrainers() {
        return trainerService.getAll().stream().map(this::mapToResponse).toList();
    }

    @GetMapping("/{id}")
    public ResponseEntity<TrainerResponse> getTrainerById(@PathVariable Long id) {
        return ResponseEntity.ok(mapToResponse(trainerService.getById(id)));
    }

    @PutMapping("/{id}")
    public ResponseEntity<TrainerResponse> updateTrainer(@PathVariable Long id, @Valid @RequestBody TrainerUpdateRequest request) {
        Trainer trainer = trainerService.getById(id);
        trainer.setFirstName(request.firstName());
        trainer.setLastName(request.lastName());
        trainer.setSpecialization(request.specialization());
        trainer.setEmail(request.email());

        return ResponseEntity.ok(mapToResponse(trainerService.save(trainer)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteTrainer(@PathVariable Long id) {
        trainerService.deleteTrainer(id);
        return ResponseEntity.ok("Trainer deleted");
    }

    @GetMapping("/{id}/workouts")
    public ResponseEntity<List<Workout>> getTrainerWorkouts(@PathVariable Long id) {
        return ResponseEntity.ok(trainerService.getById(id).getWorkouts());
    }

    private TrainerResponse mapToResponse(Trainer t) {
        return new TrainerResponse(t.getId(), t.getFirstName(), t.getLastName(), t.getSpecialization(), t.getEmail());
    }
}