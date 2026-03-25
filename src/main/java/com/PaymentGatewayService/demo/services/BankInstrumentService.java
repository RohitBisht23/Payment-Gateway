package com.PaymentGatewayService.demo.services;

import com.PaymentGatewayService.demo.Dtos.InstrumentDTO;
import com.PaymentGatewayService.demo.configs.ModelMapperConfig;
import com.PaymentGatewayService.demo.entities.BankInstruments;
import com.PaymentGatewayService.demo.entities.Instruments;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@AllArgsConstructor
@NoArgsConstructor
public class BankInstrumentService extends InstrumentService{


    @Override
    public InstrumentDTO addInstrument(int userId, InstrumentDTO instrumentDTO) {
        BankInstruments bankInstruments = mapper.map(instrumentDTO, BankInstruments.class);
        if(!userIdVSInstrumentTypeMap.containsKey(userId)) {
            userIdVSInstrumentTypeMap.put(userId, List.of(bankInstruments));
        } else {
            List<Instruments> list = userIdVSInstrumentTypeMap.get(userId);
            list.add(bankInstruments);
            userIdVSInstrumentTypeMap.put(userId, list);
        }
        System.out.println("New instrument is added successfully.");
        bankInstruments.setUserId(userId);
        return mapper.map(bankInstruments, InstrumentDTO.class);
    }

    @Override
    public List<InstrumentDTO> getInstrumentByUserId(int userId) {
        if(!userIdVSInstrumentTypeMap.containsKey(userId)) {
            System.out.println("User does not exist with this userID :"+userId);
            return null;
        } else {
            return userIdVSInstrumentTypeMap.get(userId).stream()
                    .map(inst -> mapper.map(inst, InstrumentDTO.class))
                    .toList();
        }
    }
}
