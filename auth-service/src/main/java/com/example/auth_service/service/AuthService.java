package com.example.auth_service.service;


import com.example.auth_service.Entity.User;
import com.example.auth_service.repository.UserRepository;
import com.example.auth_service.security.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    @Autowired
    private UserRepository userRepository;


    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public String login(String username , String password){

        User user = userRepository.findByUsername(username).orElseThrow();

        if(passwordEncoder.matches(password ,user.getPassword())){
            return  jwtUtil.generateToken(username , user.getRole());
        }
        throw new RuntimeException("Invalid Credentials");
    }

    public User register(User user){
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        return userRepository.save(user);
    }

}
