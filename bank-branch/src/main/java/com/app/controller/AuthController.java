package com.app.controller;
 
import com.app.entity.User;
import com.app.repo.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
 
import java.util.Optional;
 
@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "http://localhost:5173")
public class AuthController {
 
    @Autowired
    private UserRepository userRepository;
 
    @PostMapping("/register")
    public ResponseEntity<String> registerUser(@RequestBody User user){
        if(user.getUsername() == null || user.getUsername().isEmpty()){
            return ResponseEntity.badRequest().body("Username is required");
        }
 
        Optional<User> existingUser = userRepository.findByUsername(user.getUsername());
        if(existingUser.isPresent()){
            return ResponseEntity.badRequest().body("Username already exists!");
        }
 
        userRepository.save(user);
        return ResponseEntity.ok("User registered successfully!");
    }
 
    @PostMapping("/login")
    public ResponseEntity<String> loginUser(@RequestBody User user){
        if(user.getUsername() == null || user.getPassword() == null){
            return ResponseEntity.badRequest().body("Username and password are required");
        }
 
        Optional<User> existingUser = userRepository.findByUsername(user.getUsername());
        if(existingUser.isEmpty()){
            return ResponseEntity.status(404).body("User not found");
        }
 
        User u = existingUser.get();
        // Since no password encoding, direct match
        if(user.getPassword().equals(u.getPassword())){
            return ResponseEntity.ok("Login successful");
        } else {
            return ResponseEntity.status(401).body("Invalid password");
        }
    }
}
 