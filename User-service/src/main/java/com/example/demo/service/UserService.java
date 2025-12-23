package com.example.demo.service;


import com.example.demo.Repository.UserRepository;
import com.example.demo.entity.UserProfile;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;


    public UserProfile save(UserProfile userProfile) {

        return userRepository.save(userProfile);
    }

    public UserProfile getById(Long id) {

        return userRepository.findById(id).orElseThrow(() -> new RuntimeException("User not found"));
    }
}
