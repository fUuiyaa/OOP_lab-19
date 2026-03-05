package com.example.chatsapp.controller;


import com.example.chatsapp.dto.CreateUser;
import com.example.chatsapp.model.UserModel;
import com.example.chatsapp.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.Set;
import java.util.UUID;

@RestController
@RequestMapping("/user")
@RequiredArgsConstructor
public class UserController {
    private final UserRepository userRepository;

    @PostMapping("/add")
    public UUID addUser(@RequestBody CreateUser createUser){
        return userRepository.addUser(createUser.getUsername());
    }

    @GetMapping("/user-number")
    public int getUserNumber(){
        return userRepository.getUserCount();
    }

    @GetMapping("/typing")
    public Set<UserModel> getTypingUsers() {
        return userRepository.getTypingUsers();
    }

    @GetMapping("/user-list")
    public Set<UserModel> getOnlineUsers(){
        return userRepository.getOnlineUsers();
    }

}
