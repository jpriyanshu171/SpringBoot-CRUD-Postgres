package com.priyanshu.CRUD.service.serviceImpl;

import com.priyanshu.CRUD.entity.User;
import com.priyanshu.CRUD.repository.UserRepository;
import com.priyanshu.CRUD.service.UserService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {

        private UserRepository userRepository;

        private BCryptPasswordEncoder passwordEncoder=new BCryptPasswordEncoder();


        public User registerUser(User user){
                user.setPassword(passwordEncoder.encode(user.getPassword()));
                return userRepository.save(user);
        }

        public UserServiceImpl(UserRepository userRepository){
                this.userRepository=userRepository;
        }

        public User getByUsername(String username){
                return userRepository.findByUsername(username);
        }

        public boolean checkPassword(String rawPassword,String encodedPassword){
                return passwordEncoder.matches(rawPassword,encodedPassword);
        }
}
