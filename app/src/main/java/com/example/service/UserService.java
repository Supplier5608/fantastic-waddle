package com.example.service;

import com.example.model.User;
import com.example.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.Optional;

@Service
public class UserService {
    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private PasswordEncoder passwordEncoder;

    public User registerUser(String username, String email, String password) throws Exception {
        // Check if username or email already exists
        if (userRepository.existsByUsername(username)) {
            throw new Exception("Username already exists");
        }
        if (userRepository.existsByEmail(email)) {
            throw new Exception("Email already exists");
        }

        // Create new user
        User user = new User(username, email, passwordEncoder.encode(password));
        return userRepository.save(user);
    }

    public Optional<User> loginUser(String email, String password) {
        Optional<User> userOpt = userRepository.findByEmail(email);
        if (userOpt.isPresent()) {
            User user = userOpt.get();
            if (passwordEncoder.matches(password, user.getPassword()) && !user.isBlocked()) {
                return Optional.of(user);
            }
        }
        return Optional.empty();
    }

    public void blockUser(Long userId) throws Exception {
        User user = userRepository.findById(userId)
            .orElseThrow(() -> new Exception("User not found"));
        user.setBlocked(true);
        userRepository.save(user);
    }

    public void unblockUser(Long userId) throws Exception {
        User user = userRepository.findById(userId)
            .orElseThrow(() -> new Exception("User not found"));
        user.setBlocked(false);
        userRepository.save(user);
    }
}
