package com.example.biblio.service;

import com.example.biblio.entity.Member;
import com.example.biblio.exception.ResourceNotFoundException;
import com.example.biblio.repository.MemberRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MemberService {

    private final MemberRepository repo;

    public MemberService(MemberRepository repo) {
        this.repo = repo;
    }

    public List<Member> getAll() {
        return repo.findAll();
    }

    public Member getById(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Membre introuvable"));
    }

    public Member create(Member member) {
        return repo.save(member);
    }

    public Member update(Long id, Member member) {
        Member existing = getById(id);
        existing.setName(member.getName());
        existing.setEmail(member.getEmail());
        return repo.save(existing);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }
}
