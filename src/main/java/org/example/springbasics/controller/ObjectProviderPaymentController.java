package org.example.springbasics.controller;

import lombok.extern.slf4j.Slf4j;
import org.example.springbasics.service.PaymentService;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping("/v1/api/object-provider")
public class ObjectProviderPaymentController {

    ObjectProviderPaymentController(ObjectProvider<PaymentService> paymentServiceProvider) {
        log.info("ObjectProviderPaymentController initialized with ObjectProvider<PaymentService>");
        paymentServiceProvider.stream().forEach(service -> log.info("Available PaymentService implementation: {}", service.getClass().getSimpleName()));
    }
}
