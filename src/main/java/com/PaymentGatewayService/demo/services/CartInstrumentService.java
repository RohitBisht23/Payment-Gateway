package com.PaymentGatewayService.demo.services;

import com.PaymentGatewayService.demo.Dtos.InstrumentDTO;
import com.PaymentGatewayService.demo.configs.ModelMapperConfig;
import com.PaymentGatewayService.demo.entities.Instruments;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
@AllArgsConstructor
@NoArgsConstructor
public class CartInstrumentService extends InstrumentService{

    @Override
    public InstrumentDTO addInstrument(int userId, InstrumentDTO instrumentDTO) {
        return null;
    }

    @Override
    public List<InstrumentDTO> getInstrumentByUserId(int userId) {
        return null;
    }
}
