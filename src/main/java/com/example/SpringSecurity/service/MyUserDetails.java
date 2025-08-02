package com.example.SpringSecurity.service;

import com.example.SpringSecurity.dao.UserRepo;
import com.example.SpringSecurity.view.UserPrinciple;
import com.example.SpringSecurity.view.Users;
import jakarta.websocket.server.ServerEndpoint;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class MyUserDetails implements UserDetailsService {


    UserRepo userRepo;

    public MyUserDetails(UserRepo userRepo) {
        this.userRepo = userRepo;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Users user = userRepo.findByUsername(username);

        if (user==null) {
            System.out.println("User not found");
            throw new UsernameNotFoundException("Exception");
        }
        return new UserPrinciple(user);
    }
}
