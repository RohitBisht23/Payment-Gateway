package com.PaymentGatewayService.demo.controllers;


import com.PaymentGatewayService.demo.Dtos.UserDTO;
import com.PaymentGatewayService.demo.services.UserService;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/users")
public class UserController {
    private final UserService userService;


    @PostMapping("/createNewUser")
    public void addUser(@RequestBody UserDTO userDTO) {
        userService.createNewUser(userDTO);
    }

    @GetMapping("/getUserById/{userId}")
    public UserDTO getUserByUserId(@PathVariable int userId) {
        return userService.getUserByUserId(userId);
    }
}
