package com.PaymentGatewayService.demo.entities;


import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
public class CardInstruments extends Instruments{
    private String CardNumber;
    private String cvvCode;
}
