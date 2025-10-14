package com.priyanshu.CRUD.controller;


import com.priyanshu.CRUD.entity.User;
import com.priyanshu.CRUD.repository.UserRepository;
import com.priyanshu.CRUD.security.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
public class UserController {
        @Autowired
        private UserRepository userRepository;

        @Autowired
        private JwtUtil jwtUtil;

        @Autowired
        private BCryptPasswordEncoder passwordEncoder;

        //Register new user
        @PostMapping("/register")
        public User registerUser(@RequestBody User user){
                user.setPassword(passwordEncoder.encode(user.getPassword()));
                return userRepository.save(user);
        }

        @PostMapping("/login")
        public String loginUser(@RequestBody User user){
                User existingUser=userRepository.findByUsername(user.getUsername());

                if(existingUser==null){
                        return "User not found";
                }
                if (!passwordEncoder.matches(user.getPassword(), existingUser.getPassword())) {
                        return "Invalid credentials!";
                }

                return jwtUtil.generateToken(existingUser.getUsername());
        }

        @DeleteMapping("/delete/{id}")
        public void deleteUser(@PathVariable Long id) {
                userRepository.deleteById(id);
        }
}
