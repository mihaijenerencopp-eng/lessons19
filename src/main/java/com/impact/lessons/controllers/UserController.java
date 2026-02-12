package com.impact.lessons.controllers;

import com.impact.lessons.models.User;
import com.impact.lessons.services.UserService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
public class UserController {

    private final UserService userService = new UserService();

    @PostMapping("/users/create")
    public User createUser(@RequestBody User user) {

        return userService.createUser(user);
    }

    @GetMapping("/users/get_all")
    public List<User> getAllUsers() {

        return userService.getAllUsers();
    }
    @GetMapping("/users/get_by_id")
    public Optional<User> GetUserByID(@RequestParam Long){
        return userService.GetUserByid(id);
    }
    public Optional<User> GetUserByid(Long id) {
        return store.findById(id);
    }
    public Optional<User> fiindById (long id){
        return Optional.ofNullable((user.get(id));

    }
}
