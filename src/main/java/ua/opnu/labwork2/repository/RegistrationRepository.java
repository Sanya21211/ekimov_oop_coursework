package ua.opnu.labwork2.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ua.opnu.labwork2.model.Registration;
import java.util.Optional;

@Repository
public interface RegistrationRepository extends JpaRepository<Registration, Long> {
    Optional<Registration> findByWorkoutIdAndMemberIdAndStatus(Long workoutId, Long memberId, ua.opnu.labwork2.model.RegistrationStatus status);
}