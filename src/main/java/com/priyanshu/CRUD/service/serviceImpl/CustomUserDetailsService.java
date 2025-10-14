package com.priyanshu.CRUD.service.serviceImpl;

import com.priyanshu.CRUD.entity.User;
import com.priyanshu.CRUD.repository.UserRepository;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;

import java.util.Collections;

public class CustomUserDetailsService implements UserDetailsService {

        private final UserRepository userRepository;

        public CustomUserDetailsService(UserRepository userRepository){
                this.userRepository=userRepository;
        }

        public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException{
                User u= userRepository.findByUsername(username);
                if(u==null){
                        throw new UsernameNotFoundException("User not found:"+username);
                }

                GrantedAuthority authority=new SimpleGrantedAuthority(u.getRole()==null? "USER":u.getRole());
                return new org.springframework.security.core.userdetails.User(u.getUsername(), u.getPassword(), Collections.singleton(authority));
        }
}
