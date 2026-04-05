package com.corefitness.service;

import com.corefitness.model.Booking;
import com.corefitness.repository.BookingRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BookingService {
    private final BookingRepository repo;
    public BookingService(BookingRepository repo) { this.repo = repo; }
    public Booking create(Booking b) { return repo.save(b); }
    public Optional<Booking> get(Long id) { return repo.findById(id); }
    public List<Booking> list() { return repo.findAll(); }
    public void delete(Long id) { repo.deleteById(id); }
}
