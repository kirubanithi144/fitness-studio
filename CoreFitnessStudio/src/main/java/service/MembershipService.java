package com.corefitness.service;

import com.corefitness.model.Membership;
import com.corefitness.repository.MembershipRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MembershipService {
    private final MembershipRepository repo;
    public MembershipService(MembershipRepository repo) { this.repo = repo; }
    public Membership create(Membership m) { return repo.save(m); }
    public List<Membership> list() { return repo.findAll(); }
    public Optional<Membership> get(Long id) { return repo.findById(id); }
}
