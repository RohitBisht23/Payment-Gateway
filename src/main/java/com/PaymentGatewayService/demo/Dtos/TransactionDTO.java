package com.PaymentGatewayService.demo.Dtos;


import com.PaymentGatewayService.demo.enums.TransactionStatus;
import lombok.Data;

@Data
public class TransactionDTO {
    int tnxID;
    double amount;
    int senderUserId;
    int receiverUserId;
    int debitInstrumentId;
    int creditInstrumentId;
    TransactionStatus transactionStatus;
}
