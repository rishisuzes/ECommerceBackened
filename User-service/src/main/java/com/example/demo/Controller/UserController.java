package com.example.demo.Controller;


import com.example.demo.entity.UserProfile;
import com.example.demo.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping

    public UserProfile createUser(@RequestBody UserProfile userProfile){
        return userService.save(userProfile);
    }

    @GetMapping("/{id}")

    public UserProfile getUser(@PathVariable Long id){
        return userService.getById(id);
    }
}
