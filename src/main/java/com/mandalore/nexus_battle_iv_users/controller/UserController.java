package com.mandalore.nexus_battle_iv_users.controller;

import com.mandalore.nexus_battle_iv_users.domain.dto.request.UserRequest;
import com.mandalore.nexus_battle_iv_users.domain.dto.response.UserResponse;
import com.mandalore.nexus_battle_iv_users.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    @Autowired
    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public UserResponse createUser(@RequestBody UserRequest user) {
        return userService.registerUser(user);
    }

    @PatchMapping
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public UserResponse updateUser(@RequestBody UserRequest user) {
        return userService.updateUser(user);
    }

    @GetMapping("/{username}")
    @ResponseStatus(HttpStatus.OK)
    public UserResponse getUserByUsername(@PathVariable String username) {
        return userService.findByUsername(username);
    }

    @PatchMapping("/{username}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void changeActivation(@PathVariable String username) {
        userService.changeActivation(username);
    }

}
