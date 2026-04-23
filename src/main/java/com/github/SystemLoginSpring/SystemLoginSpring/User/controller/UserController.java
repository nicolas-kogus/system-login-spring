package com.github.SystemLoginSpring.SystemLoginSpring.User.controller;

import com.github.SystemLoginSpring.SystemLoginSpring.User.model.User;
import com.github.SystemLoginSpring.SystemLoginSpring.User.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserRepository userRepository;

    @PostMapping("/save-user")
    public User saveUser(@RequestBody User user) {return userRepository.save(user);}

    @GetMapping("/{id}")
    public User findUserById(@PathVariable("id") String id) {return userRepository.findById(id).orElse(null);}

    @GetMapping("/find-allUsers")
    public List<User> findAllUsers() {return userRepository.findAll();}

    @DeleteMapping("/{id}")
    public void deleteUserByID(@PathVariable("id") String id) {
        if (userRepository.findById(id).isPresent()) {
            userRepository.deleteById(id);

            System.out.println("User successfully deleted!");
        }

        else {
            System.out.println("User does not exist.");
        }
    }
}
