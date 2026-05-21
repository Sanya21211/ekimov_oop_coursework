package ua.opnu.labwork2.controller;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ua.opnu.labwork2.dto.*;
import ua.opnu.labwork2.model.Member;
import ua.opnu.labwork2.model.Registration;
import ua.opnu.labwork2.service.MemberService;
import java.util.List;

@RestController
@RequestMapping("/members")
public class MemberController {
    private final MemberService memberService;
    public MemberController(MemberService memberService) { this.memberService = memberService; }

    @GetMapping
    public List<MemberResponse> getAll() {
        return memberService.getAll().stream().map(this::mapToResponse).toList();
    }

    @PostMapping
    public ResponseEntity<MemberResponse> create(@Valid @RequestBody MemberCreateRequest request) {
        Member member = new Member();
        member.setFirstName(request.firstName());
        member.setLastName(request.lastName());
        member.setEmail(request.email());
        member.setPhone(request.phone());

        return ResponseEntity.ok(mapToResponse(memberService.save(member)));
    }

    @GetMapping("/{id}/registrations")
    public ResponseEntity<List<Registration>> getMemberRegistrations(@PathVariable Long id) {
        return ResponseEntity.ok(memberService.getById(id).getRegistrations());
    }

    private MemberResponse mapToResponse(Member m) {
        return new MemberResponse(m.getId(), m.getFirstName(), m.getLastName(), m.getEmail(), m.getPhone());
    }
}