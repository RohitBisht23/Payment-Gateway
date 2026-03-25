package com.PaymentGatewayService.demo.services;


import com.PaymentGatewayService.demo.Dtos.InstrumentDTO;
import com.PaymentGatewayService.demo.configs.ModelMapperConfig;
import com.PaymentGatewayService.demo.entities.Instruments;
import com.PaymentGatewayService.demo.enums.InstrumentType;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public abstract class InstrumentService {
    Map<Integer, List<Instruments>> userIdVSInstrumentTypeMap = new HashMap<>();
    org.modelmapper.ModelMapper mapper;

    public abstract InstrumentDTO addInstrument(int userId, InstrumentDTO instrumentDTO);

    public abstract List<InstrumentDTO> getInstrumentByUserId(int userId);

    public InstrumentDTO getInstrumentByInstrumentIdForUser(int instrumentId, int userId) {
        List<Instruments> allInstruments = userIdVSInstrumentTypeMap.get(userId);

        for(Instruments instruments : allInstruments) {
            if(instruments.getInstrumentId() == instrumentId) {
                return mapper.map(instruments, InstrumentDTO.class);
            }
        }
        System.out.println("Instrument does for exist for user id :"+userId+" and instrument id:"+instrumentId);
        return null;
    }

}
