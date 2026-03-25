package com.PaymentGatewayService.demo.entities;


import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class User {
    private int userId;
    private String userName;
    private String email;
}
