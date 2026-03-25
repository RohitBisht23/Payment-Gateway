package com.PaymentGatewayService.demo.services;


import com.PaymentGatewayService.demo.Dtos.UserDTO;
import com.PaymentGatewayService.demo.entities.User;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {
    private final org.modelmapper.ModelMapper mapper;
    static List<User> usersList = new ArrayList<>();

    public void createNewUser(UserDTO userDTO) {
        User newUser = mapper.map(userDTO, User.class);
        if(!usersList.contains(newUser)) {
            usersList.add(newUser);
        }
    }

    public UserDTO getUserByUserId(int userId) {
        for(User user : usersList) {
            if(user.getUserId() == userId) {
                return mapper.map(user, UserDTO.class);
            } else {
                System.out.println("No user is found with id :"+userId);
            }
        }
        return null;
    }
}
