package ua.opnu.labwork2.service;

import org.springframework.stereotype.Service;
import ua.opnu.labwork2.exception.DuplicateResourceException;
import ua.opnu.labwork2.exception.ResourceNotFoundException;
import ua.opnu.labwork2.model.Member;
import ua.opnu.labwork2.repository.MemberRepository;
import java.util.List;

@Service
public class MemberService {
    private final MemberRepository memberRepository;
    public MemberService(MemberRepository memberRepository) { this.memberRepository = memberRepository; }

    public List<Member> getAll() { return memberRepository.findAll(); }

    public Member getById(Long id) {
        return memberRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Member not found with id: " + id));
    }

    public Member save(Member member) {
        // Business Rule 1: Unique Email Check
        memberRepository.findByEmail(member.getEmail()).ifPresent(m -> {
            if(!m.getId().equals(member.getId())) {
                throw new DuplicateResourceException("Member with email " + member.getEmail() + " already exists.");
            }
        });
        return memberRepository.save(member);
    }
}