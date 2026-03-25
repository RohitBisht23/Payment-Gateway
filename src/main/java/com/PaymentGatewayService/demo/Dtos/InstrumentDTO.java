package com.PaymentGatewayService.demo.Dtos;


import com.PaymentGatewayService.demo.enums.InstrumentType;
import lombok.Data;

@Data
public class InstrumentDTO {
    int instrumentId;
    InstrumentType instrumentType;
    String backNumber;
    String ifscCode;
    String cardNumber;
    String cvvCode;
    int userID;
}
