package org.example.springbasics.controller;

import lombok.extern.slf4j.Slf4j;
import org.example.springbasics.dto.PaymentRequestDTO;
import org.example.springbasics.dto.PaymentResponseDTO;
import org.example.springbasics.service.PaymentService;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping("/v1/api/qualified")
public class QualifiedPaymentController {
    private final PaymentService paymentService;

    QualifiedPaymentController(@Qualifier("bit") PaymentService paymentService) {
        log.info("QualifiedPaymentController initialized with BitPaymentServiceImpl");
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
