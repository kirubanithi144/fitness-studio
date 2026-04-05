package com.corefitness.controller;

import com.corefitness.model.Booking;
import com.corefitness.service.BookingService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/bookings")
@CrossOrigin(origins = "*")
public class BookingController {
    private final BookingService svc;
    public BookingController(BookingService svc) { this.svc = svc; }

    @GetMapping
    public ResponseEntity<List<Booking>> list() { return ResponseEntity.ok(svc.list()); }

    @PostMapping
    public ResponseEntity<Booking> create(@RequestBody Booking b) { return ResponseEntity.ok(svc.create(b)); }

    @GetMapping("/{id}")
    public ResponseEntity<?> get(@PathVariable Long id) {
        return svc.get(id).map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) { svc.delete(id); return ResponseEntity.noContent().build(); }
}
