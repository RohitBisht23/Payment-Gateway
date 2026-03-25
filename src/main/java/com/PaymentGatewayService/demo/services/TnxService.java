package com.PaymentGatewayService.demo.services;


import com.PaymentGatewayService.demo.Dtos.InstrumentDTO;
import com.PaymentGatewayService.demo.Dtos.TransactionDTO;
import com.PaymentGatewayService.demo.controllers.InstrumentController;
import com.PaymentGatewayService.demo.entities.Instruments;
import com.PaymentGatewayService.demo.entities.Transaction;
import com.PaymentGatewayService.demo.enums.TransactionStatus;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
@Getter
@Setter
public class TnxService {

    private InstrumentController instrumentController;
    private Processor processor;
    private Map<Integer, List<Transaction>> userIdVSTransactionList = new HashMap<>();
    private final org.modelmapper.ModelMapper mapper;

    public TransactionDTO makePayment(TransactionDTO transactionDTO) {

        //Get sender instrument details
        InstrumentDTO senderInstrumentDTO = instrumentController.getInstrumentByInstrumentIdForUser(transactionDTO.getDebitInstrumentId(), transactionDTO.getSenderUserId());

        //Get receiver instrument details
        InstrumentDTO receiverInstrumentDTO = instrumentController.getInstrumentByInstrumentIdForUser(transactionDTO.getCreditInstrumentId(), transactionDTO.getReceiverUserId());

        //Pass data to processor
        processor.process(senderInstrumentDTO, receiverInstrumentDTO);

        //Based on processor response we will set the transaction, but for now coding hardCode the transaction status as success

        Transaction transaction = new Transaction();
        transaction.setAmount(100);
        transaction.setTnxID(1000100011);
        transaction.setSenderUserId(transactionDTO.getSenderUserId());
        transaction.setReceiverUserId(transactionDTO.getReceiverUserId());
        transaction.setCreditInstrumentId(receiverInstrumentDTO.getInstrumentId());
        transaction.setDebitInstrumentId(senderInstrumentDTO.getInstrumentId());
        transaction.setTransactionStatus(TransactionStatus.SUCCESS);

        //Transaction history for sender
        List<Transaction> senderUserVSTransactionList = userIdVSTransactionList.get(transaction.getSenderUserId());

        if(senderUserVSTransactionList == null) {
            List<Transaction> newList = List.of(transaction);
            userIdVSTransactionList.put(transaction.getSenderUserId(), newList);
        }


        assert senderUserVSTransactionList != null;
        senderUserVSTransactionList.add(transaction);

        //Transaction history for receiver
        List<Transaction> receiverUserVSTransactionList = userIdVSTransactionList.get(transaction.getReceiverUserId());

        if(receiverUserVSTransactionList == null) {
            List<Transaction> newList = List.of(transaction);
            userIdVSTransactionList.put(transaction.getReceiverUserId(), newList);
        }

        senderUserVSTransactionList.add(transaction);

        transactionDTO.setTnxID(transaction.getTnxID());
        transactionDTO.setTransactionStatus(transaction.getTransactionStatus());
        return transactionDTO;
    }

    public List<TransactionDTO> getTransactionHistoryByUserId(int userId) {
        if(userIdVSTransactionList.containsKey(userId)) {
            return userIdVSTransactionList.get(userId).stream()
                    .map(tnx -> mapper.map(tnx, TransactionDTO.class))
                    .toList();
        }
        System.out.println("No transaction found for user Id :"+userId);
        return null;
    }
}
