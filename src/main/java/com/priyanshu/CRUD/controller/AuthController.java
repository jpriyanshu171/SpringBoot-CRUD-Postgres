package com.priyanshu.CRUD.controller;

import com.priyanshu.CRUD.dto.LoginRequest;
import com.priyanshu.CRUD.dto.LoginResponse;
import com.priyanshu.CRUD.entity.User;
import com.priyanshu.CRUD.repository.UserRepository;
import com.priyanshu.CRUD.security.JwtUtil;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {

        private final AuthenticationManager authenticationManager;
        private final UserRepository userRepository;
        private final BCryptPasswordEncoder passwordEncoder;
        private final JwtUtil jwtUtil;

        public AuthController(AuthenticationManager authenticationManager, UserRepository userRepository, BCryptPasswordEncoder passwordEncoder, JwtUtil jwtUtil) {
                this.authenticationManager = authenticationManager;
                this.userRepository = userRepository;
                this.passwordEncoder = passwordEncoder;
                this.jwtUtil = jwtUtil;
        }

        @PostMapping("/register")
        public ResponseEntity<String> register(@RequestBody User user) {
                if (userRepository.findByUsername(user.getUsername()) != null) {
                        return ResponseEntity.status(409).body("Username already taken!!!");
                }
                user.setPassword((passwordEncoder.encode(user.getPassword())));
                if (user.getRole() == null) {
                        user.setRole("USER");
                }
                userRepository.save(user);
                return ResponseEntity.ok("User registered successfully!");
        }

        @PostMapping("/login")
        public ResponseEntity<String> login(@RequestBody LoginRequest request) {
                try {
                        Authentication authentication = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword()));
                        String token = jwtUtil.generateToken(request.getUsername());
                        return ResponseEntity.ok(token);

                } catch (AuthenticationException e) {
                        return ResponseEntity.status(401).body("Invalid credentials!!!");
                }
        }
}
