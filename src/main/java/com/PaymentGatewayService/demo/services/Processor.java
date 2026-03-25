package com.PaymentGatewayService.demo.services;

import com.PaymentGatewayService.demo.Dtos.InstrumentDTO;
import org.springframework.stereotype.Service;

@Service
public class Processor {
    public void process(InstrumentDTO senderInstrumentDTO, InstrumentDTO receiverInstrumentDTO) {
        System.out.println("Processing the transaction");
    }
}
