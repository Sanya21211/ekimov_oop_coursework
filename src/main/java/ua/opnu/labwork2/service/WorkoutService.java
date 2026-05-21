package ua.opnu.labwork2.service;

import org.springframework.stereotype.Service;
import ua.opnu.labwork2.exception.ResourceNotFoundException;
import ua.opnu.labwork2.model.Workout;
import ua.opnu.labwork2.repository.WorkoutRepository;
import ua.opnu.labwork2.repository.TrainerRepository;
import java.util.List;

@Service
public class WorkoutService {
    private final WorkoutRepository workoutRepository;
    private final TrainerRepository trainerRepository;

    public WorkoutService(WorkoutRepository workoutRepository, TrainerRepository trainerRepository) {
        this.workoutRepository = workoutRepository;
        this.trainerRepository = trainerRepository;
    }

    public List<Workout> getAll() { return workoutRepository.findAll(); }

    public Workout getById(Long id) {
        return workoutRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Workout not found with id: " + id));
    }

    public Workout save(Workout workout) {
        // Business Rule 2: Check if linked Trainer exists
        if (workout.getTrainer() != null && !trainerRepository.existsById(workout.getTrainer().getId())) {
            throw new ResourceNotFoundException("Linked Trainer not found with id: " + workout.getTrainer().getId());
        }
        return workoutRepository.save(workout);
    }
}