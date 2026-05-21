package ua.opnu.labwork2.controller;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ua.opnu.labwork2.dto.*;
import ua.opnu.labwork2.dto.*;
import ua.opnu.labwork2.model.Member;
import ua.opnu.labwork2.model.Registration;
import ua.opnu.labwork2.model.RegistrationStatus;
import ua.opnu.labwork2.model.Workout;
import ua.opnu.labwork2.service.RegistrationService;
import java.util.List;

@RestController
@RequestMapping("/registrations")
public class RegistrationController {

    private final RegistrationService registrationService;
    public RegistrationController(RegistrationService registrationService) {
        this.registrationService = registrationService;
    }

    @PostMapping
    public ResponseEntity<RegistrationResponse> createRegistration(@Valid @RequestBody RegistrationCreateRequest request) {
        Registration reg = new Registration();
        reg.setRegistrationDate(request.registrationDate());
        reg.setStatus(RegistrationStatus.valueOf(request.status()));

        Workout w = new Workout(); w.setId(request.workoutId());
        Member m = new Member(); m.setId(request.memberId());
        reg.setWorkout(w);
        reg.setMember(m);

        return ResponseEntity.ok(mapToResponse(registrationService.save(reg)));
    }

    @GetMapping
    public List<RegistrationResponse> getAllRegistrations() {
        return registrationService.getAll().stream().map(this::mapToResponse).toList();
    }

    @GetMapping("/{id}")
    public ResponseEntity<RegistrationResponse> getRegistrationById(@PathVariable Long id) {
        return ResponseEntity.ok(mapToResponse(registrationService.getById(id)));
    }

    @PutMapping("/{id}")
    public ResponseEntity<RegistrationResponse> updateRegistration(@PathVariable Long id, @Valid @RequestBody RegistrationUpdateRequest request) {
        Registration reg = registrationService.getById(id);
        reg.setRegistrationDate(request.registrationDate());
        reg.setStatus(RegistrationStatus.valueOf(request.status()));
        return ResponseEntity.ok(mapToResponse(registrationService.save(reg)));
    }

    @PutMapping("/{id}/status")
    public ResponseEntity<RegistrationResponse> updateStatus(@PathVariable Long id, @Valid @RequestBody StatusUpdateRequest request) {
        Registration reg = registrationService.getById(id);
        reg.setStatus(RegistrationStatus.valueOf(request.status()));
        return ResponseEntity.ok(mapToResponse(registrationService.save(reg)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteRegistration(@PathVariable Long id) {
        registrationService.delete(id);
        return ResponseEntity.ok("Registration deleted");
    }

    private RegistrationResponse mapToResponse(Registration r) {
        return new RegistrationResponse(r.getId(), r.getRegistrationDate(), r.getStatus().name());
    }
}