package org.example.springbasics.controller;

import org.example.springbasics.dto.PaymentRequestDTO;
import org.example.springbasics.dto.PaymentResponseDTO;
import org.example.springbasics.service.PaymentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/v1/api")
public class PaymentController {

    private final Map<String, PaymentService> paymentServiceMap;

    public PaymentController(Map<String, PaymentService> paymentServiceMap) {
        this.paymentServiceMap = paymentServiceMap;
    }

    @PostMapping("/pay")
    public ResponseEntity<PaymentResponseDTO> pay(@RequestBody PaymentRequestDTO requestDto) {
        String paymentMode = requestDto.getMode();
        PaymentService paymentService = paymentServiceMap.get(paymentMode);
        if (paymentService == null) {
            throw new IllegalArgumentException("Unsupported payment mode: " + paymentMode);
        } else {
            String result = paymentService.pay(
                    requestDto.getAmount(),
                    paymentMode,
                    requestDto.getSender(),
                    requestDto.getReceiver()
            );
            return ResponseEntity.ok(new PaymentResponseDTO(result));
        }
    }
}
