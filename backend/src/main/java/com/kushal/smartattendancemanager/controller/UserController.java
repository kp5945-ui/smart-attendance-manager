package com.kushal.smartattendancemanager.controller;

import com.kushal.smartattendancemanager.dto.LoginRequestDTO;
import com.kushal.smartattendancemanager.dto.LoginResponseDTO;
import com.kushal.smartattendancemanager.dto.UserDTO;
import com.kushal.smartattendancemanager.dto.UserRequestDTO;
import com.kushal.smartattendancemanager.entity.User;
import com.kushal.smartattendancemanager.service.UserService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping
    public List<UserDTO> getUsers() {

        return userService.getAllUsers()
                .stream()
                .map(userService::convertToDTO)
                .collect(Collectors.toList());
    }

    @PostMapping
    public User createUser(@Valid @RequestBody UserRequestDTO requestDTO) {

        User user = new User();

        user.setFullName(requestDTO.getFullName());
        user.setEmail(requestDTO.getEmail());
        user.setPassword(requestDTO.getPassword());

        return userService.saveUser(user);
    }

    @DeleteMapping("/{userId}")
    public String deleteUser(@PathVariable Long userId) {
        userService.deleteUser(userId);
        return "User deleted successfully";
    }

    @PutMapping("/{userId}")
    public User updateUser(@PathVariable Long userId,
                           @RequestBody User updatedUser) {
        return userService.updateUser(userId, updatedUser);
    }

    @PostMapping("/login")
public LoginResponseDTO login(
        @RequestBody LoginRequestDTO request) {

    return userService.login(request);
}
}
