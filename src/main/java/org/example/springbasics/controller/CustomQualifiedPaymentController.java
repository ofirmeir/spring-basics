package org.example.springbasics.controller;

import lombok.extern.slf4j.Slf4j;
import org.example.springbasics.dto.PaymentRequestDTO;
import org.example.springbasics.dto.PaymentResponseDTO;
import org.example.springbasics.service.CustomPaymentQualifier;
import org.example.springbasics.service.PaymentService;
import org.example.springbasics.service.PaymentType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping("/v1/api/custom")
public class CustomQualifiedPaymentController {
    private final PaymentService paymentService;

    public CustomQualifiedPaymentController(@CustomPaymentQualifier(PaymentType.BIT) PaymentService paymentService) {
        log.info("CustomQualifiedPaymentController initialized with paymentService: {}", paymentService);
        this.paymentService = paymentService;
    }

    @PostMapping("/pay")
    public ResponseEntity<PaymentResponseDTO> pay(@RequestBody PaymentRequestDTO requestDto) {
        String paymentMode = requestDto.getMode();

        if (!paymentMode.equalsIgnoreCase("bit")) {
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
