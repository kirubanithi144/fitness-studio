package com.corefitness.service;

import com.corefitness.dto.LoginRequest;
import com.corefitness.dto.RegisterRequest;
import com.corefitness.exception.UserAlreadyExistsException;
import com.corefitness.model.User;
import com.corefitness.repository.UserRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {
    private final UserRepository userRepository;
    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    public UserService(UserRepository repo) { this.userRepository = repo; }

    public String register(RegisterRequest req) {
        Optional<User> ex = userRepository.findByEmail(req.getEmail());
        if (ex.isPresent()) throw new UserAlreadyExistsException("Email already registered!");
        User u = new User(req.getName(), req.getEmail(), encoder.encode(req.getPassword()));
        userRepository.save(u);
        return "Registered successfully";
    }

    public Optional<User> login(LoginRequest req) {
        Optional<User> opt = userRepository.findByEmail(req.getEmail());
        if (opt.isPresent()) {
            User u = opt.get();
            if (encoder.matches(req.getPassword(), u.getPassword())) return Optional.of(u);
        }
        return Optional.empty();
    }

    public Optional<User> findById(Long id) { return userRepository.findById(id); }
}
