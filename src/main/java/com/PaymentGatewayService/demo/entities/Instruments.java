package com.PaymentGatewayService.demo.entities;


import com.PaymentGatewayService.demo.enums.InstrumentType;
import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public abstract class Instruments {
    private int instrumentId;
    private int userId;
    private InstrumentType instrumentType;
}
