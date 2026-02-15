package com.souma.cruddemo.controller;

import com.souma.cruddemo.model.User;
import com.souma.cruddemo.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;

@RestController
@RequestMapping("/users")
public class UserController {


    private final UserService userService;

    // constructor injection
    public UserController(UserService userService) {
        this.userService = userService;
    }

    // CREATE user
    @PostMapping
    public User createUser(@RequestBody User user) {
        return userService.createUser(user);
    }

    // GET all users
    @GetMapping
    public Collection<User> getUsers() {
        return userService.getUsers();
    }

    // DELETE user by id
    @DeleteMapping("/{id}")
    public void deleteUser(@PathVariable int id) {
        userService.deleteUser(id);
    }

    // EDIT user
    @PutMapping("/{id}")
    public void editUser(@PathVariable int id, @RequestBody User user) {
        userService.editUser(id, user);
    }
}