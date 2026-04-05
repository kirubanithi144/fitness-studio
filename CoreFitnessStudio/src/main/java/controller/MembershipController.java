package com.corefitness.controller;

import com.corefitness.model.Membership;
import com.corefitness.service.MembershipService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/memberships")
@CrossOrigin(origins = "*")
public class MembershipController {
    private final MembershipService svc;
    public MembershipController(MembershipService svc) { this.svc = svc; }

    @GetMapping
    public ResponseEntity<List<Membership>> list() { return ResponseEntity.ok(svc.list()); }

    @PostMapping
    public ResponseEntity<Membership> create(@RequestBody Membership m) { return ResponseEntity.ok(svc.create(m)); }
}
