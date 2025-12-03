package com.venkatdhruv.controller;

import java.util.Objects;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.venkatdhruv.entity.User;
import com.venkatdhruv.repository.UserRepository;
import com.venkatdhruv.service.UserService;


@RestController
public class UserController {

    private  final UserRepository userRepository;
    private final UserService userService;

    public UserController(UserRepository userRepository, UserService userService) {
        this.userRepository = userRepository;
        this.userService = userService;
    }

    @PostMapping("/register")
    public User registerUser(@RequestBody User entity) {
        return userService.registerUser(entity);
    }

    @PostMapping("/login")
    public String login(@RequestBody User user) {
        
        return userService.verifyUser(user);
    }
    


    
    

}
