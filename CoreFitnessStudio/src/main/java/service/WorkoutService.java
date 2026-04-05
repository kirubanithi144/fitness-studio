package com.corefitness.service;

import com.corefitness.model.Workout;
import com.corefitness.repository.WorkoutRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class WorkoutService {
    private final WorkoutRepository repo;
    public WorkoutService(WorkoutRepository repo) { this.repo = repo; }
    public Workout create(Workout w) { return repo.save(w); }
    public List<Workout> list() { return repo.findAll(); }
    public Optional<Workout> get(Long id) { return repo.findById(id); }
    public void delete(Long id) { repo.deleteById(id); }
}
