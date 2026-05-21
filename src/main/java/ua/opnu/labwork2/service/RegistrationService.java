package ua.opnu.labwork2.service;

import org.springframework.stereotype.Service;
import ua.opnu.labwork2.exception.BadRequestException;
import ua.opnu.labwork2.exception.ConflictOperationException;
import ua.opnu.labwork2.exception.ResourceNotFoundException;
import ua.opnu.labwork2.model.Registration;
import ua.opnu.labwork2.model.RegistrationStatus;
import ua.opnu.labwork2.repository.RegistrationRepository;
import ua.opnu.labwork2.repository.WorkoutRepository;
import ua.opnu.labwork2.repository.MemberRepository;

import java.util.List;

@Service
public class RegistrationService {
    private final RegistrationRepository registrationRepository;
    private final WorkoutRepository workoutRepository;
    private final MemberRepository memberRepository;

    public RegistrationService(RegistrationRepository registrationRepository, WorkoutRepository workoutRepository, MemberRepository memberRepository) {
        this.registrationRepository = registrationRepository;
        this.workoutRepository = workoutRepository;
        this.memberRepository = memberRepository;
    }

    public List<Registration> getAll() { return registrationRepository.findAll(); }

    public Registration getById(Long id) {
        return registrationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Registration not found with id: " + id));
    }

    public Registration save(Registration registration) {
        // Business Rule 2: Check if related entities exist
        var workout = workoutRepository.findById(registration.getWorkout().getId())
                .orElseThrow(() -> new ResourceNotFoundException("Workout not found with id: " + registration.getWorkout().getId()));

        if (!memberRepository.existsById(registration.getMember().getId())) {
            throw new ResourceNotFoundException("Member not found with id: " + registration.getMember().getId());
        }

        // Business Rule 5: Date domain logic verification
        if (registration.getRegistrationDate().isAfter(workout.getDate())) {
            throw new BadRequestException("Registration date cannot be after the actual workout date.");
        }

        // Business Rule 3: Avoid duplicates for active registrations
        if (registration.getStatus() == RegistrationStatus.PENDING || registration.getStatus() == RegistrationStatus.CONFIRMED) {
            registrationRepository.findByWorkoutIdAndMemberIdAndStatus(
                            registration.getWorkout().getId(), registration.getMember().getId(), registration.getStatus())
                    .ifPresent(r -> {
                        if(!r.getId().equals(registration.getId())) {
                            throw new ConflictOperationException("Active registration for this member and workout already exists.");
                        }
                    });
        }

        return registrationRepository.save(registration);
    }

    public void delete(Long id) {
        if(!registrationRepository.existsById(id)) {
            throw new ResourceNotFoundException("Registration not found with id: " + id);
        }
        registrationRepository.deleteById(id);
    }
}