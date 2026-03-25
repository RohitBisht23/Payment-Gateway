package com.PaymentGatewayService.demo.services;

import com.PaymentGatewayService.demo.enums.InstrumentType;
import org.springframework.stereotype.Service;

@Service
public class InstrumentServiceFactory {
    public InstrumentService getInstrumentService(InstrumentType instrumentType) {
        if(instrumentType == InstrumentType.BANK) {
            return new BankInstrumentService();
        } else if(instrumentType == InstrumentType.CARD) {
            return new CartInstrumentService();
        }
        return null;
    }
}
