package com.PaymentGatewayService.demo.entities;


import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
public class BankInstruments extends Instruments{
    private String bankAcNumber;
    private String ifscCode;
}
