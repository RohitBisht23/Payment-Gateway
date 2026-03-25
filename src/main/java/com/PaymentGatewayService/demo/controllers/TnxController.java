package com.PaymentGatewayService.demo.controllers;


import com.PaymentGatewayService.demo.Dtos.TransactionDTO;
import com.PaymentGatewayService.demo.services.TnxService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/transaction")
public class TnxController {
    private TnxService tnxService;

    @PostMapping("/makePayment")
    public TransactionDTO makePayment(@RequestBody TransactionDTO tnxDTO) {
        return tnxService.makePayment(tnxDTO);
    }

    @GetMapping("/getTransactionHistoryByUserId/{userId}")
    public List<TransactionDTO> getTransactionHistoryByUserId(@PathVariable int userId) {
        return tnxService.getTransactionHistoryByUserId(userId);
    }
}
