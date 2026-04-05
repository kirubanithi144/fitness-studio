package com.corefitness.controller;

import com.corefitness.dto.ApiResponse;
import com.corefitness.dto.LoginRequest;
import com.corefitness.dto.RegisterRequest;
import com.corefitness.model.User;
import com.corefitness.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class AuthController {

    private final UserService userService;
    public AuthController(UserService userService) { this.userService = userService; }

    @PostMapping("/register")
    public ResponseEntity<ApiResponse> register(@Valid @RequestBody RegisterRequest req) {
        String msg = userService.register(req);
        return new ResponseEntity<>(new ApiResponse("success", msg), HttpStatus.CREATED);
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@Valid @RequestBody LoginRequest req) {
        Optional<User> u = userService.login(req);
        if (u.isPresent()) {
            Map<String, Object> m = new HashMap<>();
            m.put("status", "success");
            m.put("message", "Login successful");
            m.put("name", u.get().getName());
            m.put("id", u.get().getId());
            return ResponseEntity.ok(m);
        }
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(new ApiResponse("error", "Invalid credentials"));
    }

    // lightweight test endpoint
    @GetMapping("/test")
    public ResponseEntity<String> test() { return ResponseEntity.ok("CoreFitness backend running"); }
}
