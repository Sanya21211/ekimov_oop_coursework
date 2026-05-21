package ua.opnu.labwork2.service;

import org.springframework.stereotype.Service;
import ua.opnu.labwork2.exception.DuplicateResourceException;
import ua.opnu.labwork2.exception.ResourceNotFoundException;
import ua.opnu.labwork2.model.Trainer;
import ua.opnu.labwork2.repository.TrainerRepository;
import java.util.List;

@Service
public class TrainerService {
    private final TrainerRepository trainerRepository;
    public TrainerService(TrainerRepository trainerRepository) { this.trainerRepository = trainerRepository; }

    public List<Trainer> getAll() { return trainerRepository.findAll(); }

    public Trainer getById(Long id) {
        return trainerRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Trainer not found with id: " + id));
    }

    public Trainer save(Trainer trainer) {
        // Business Rule 1: Unique Email Check
        trainerRepository.findByEmail(trainer.getEmail()).ifPresent(t -> {
            if(!t.getId().equals(trainer.getId())) {
                throw new DuplicateResourceException("Trainer with email " + trainer.getEmail() + " already exists.");
            }
        });
        return trainerRepository.save(trainer);
    }

    public void deleteTrainer(Long id) {
        Trainer trainer = getById(id);
        trainerRepository.delete(trainer);
    }
}