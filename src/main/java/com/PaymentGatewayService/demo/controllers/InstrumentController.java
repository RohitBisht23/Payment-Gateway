package com.PaymentGatewayService.demo.controllers;


import com.PaymentGatewayService.demo.Dtos.InstrumentDTO;
import com.PaymentGatewayService.demo.enums.InstrumentType;
import com.PaymentGatewayService.demo.services.InstrumentService;
import com.PaymentGatewayService.demo.services.InstrumentServiceFactory;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/userInstruments")
public class InstrumentController {
    InstrumentServiceFactory instrumentServiceFactory;
    InstrumentService instrumentService;

    @PostMapping("/addInstruments")
    public InstrumentDTO addInstrument(@RequestBody  InstrumentDTO instrumentDTO) {
        InstrumentService instrumentController = instrumentServiceFactory.
                getInstrumentService(instrumentDTO.getInstrumentType());

        return instrumentController.addInstrument(instrumentDTO.getUserID(), instrumentDTO);
    }

    @GetMapping("/getAllInstruments/{userId}")
    public List<InstrumentDTO> getAllInstrumentByUserId(@PathVariable int userId) {
        InstrumentService  bankInstruments = instrumentServiceFactory.getInstrumentService(InstrumentType.BANK);
        InstrumentService cardInstruments = instrumentServiceFactory.getInstrumentService(InstrumentType.CARD);

        List<InstrumentDTO> instrumentDTOS = bankInstruments.getInstrumentByUserId(userId);
        instrumentDTOS.addAll(cardInstruments.getInstrumentByUserId(userId));

        return instrumentDTOS;
    }

    @GetMapping("/getInstrumentById/{instrumentId}/userId/{userId}")
    public InstrumentDTO getInstrumentByInstrumentIdForUser(@PathVariable int instrumentId, int userId) {
        return instrumentService.getInstrumentByInstrumentIdForUser(instrumentId, userId);
    }
}
