package com.PaymentGatewayService.demo.entities;


import com.PaymentGatewayService.demo.enums.TransactionStatus;
import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class Transaction {
    int tnxID;
    double amount;
    int senderUserId;
    int receiverUserId;
    int debitInstrumentId;
    int creditInstrumentId;
    TransactionStatus transactionStatus;
}
