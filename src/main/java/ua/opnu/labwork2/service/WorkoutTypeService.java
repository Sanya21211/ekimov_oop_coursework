package ua.opnu.labwork2.service;

import org.springframework.stereotype.Service;
import ua.opnu.labwork2.exception.ConflictOperationException;
import ua.opnu.labwork2.exception.ResourceNotFoundException;
import ua.opnu.labwork2.model.WorkoutType;
import ua.opnu.labwork2.repository.WorkoutTypeRepository;
import java.util.List;

@Service
public class WorkoutTypeService {
    private final WorkoutTypeRepository workoutTypeRepository;
    public WorkoutTypeService(WorkoutTypeRepository workoutTypeRepository) { this.workoutTypeRepository = workoutTypeRepository; }

    public List<WorkoutType> getAll() { return workoutTypeRepository.findAll(); }

    public WorkoutType getById(Long id) {
        return workoutTypeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Workout type not found with id: " + id));
    }

    public WorkoutType save(WorkoutType workoutType) { return workoutTypeRepository.save(workoutType); }

    public void delete(Long id) {
        WorkoutType type = getById(id);
        // Business Rule 4: Prevent deletion if entity is assigned to active workouts
        if (!type.getWorkouts().isEmpty()) {
            throw new ConflictOperationException("Cannot delete workout type because it is linked to existing workouts.");
        }
        workoutTypeRepository.delete(type);
    }
}