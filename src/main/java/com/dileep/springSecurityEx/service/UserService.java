package com.dileep.springSecurityEx.service;

import com.dileep.springSecurityEx.model.Users;
import com.dileep.springSecurityEx.repo.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService  {
    @Autowired
    private UserRepo urepo;
    @Autowired
    private JwtService jwtserv;

    @Autowired
    AuthenticationManager authManager;

   private BCryptPasswordEncoder encoder = new BCryptPasswordEncoder(10);

    public Users register(Users user) {
        user.setPassword(encoder.encode(user.getPassword()));

        urepo.save(user);


        return user;
    }

    public String verify(Users user) {
        Authentication authentication =  authManager
                .authenticate(new UsernamePasswordAuthenticationToken(user.getUsername(),user.getPassword()));
        if(authentication.isAuthenticated()) {
           return jwtserv.generateToken(user.getUsername());
        }
        return "Fail";
    }
}
