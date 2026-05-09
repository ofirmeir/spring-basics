package org.example.springbasics.controller;

import lombok.extern.slf4j.Slf4j;
import org.example.springbasics.service.PaymentService;
import org.springframework.beans.factory.BeanFactory;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping("/v1/api/bean-factory")
public class BeanFactoryPaymentController {

    private final PaymentService paymentService;

    BeanFactoryPaymentController(BeanFactory beanFactory) {
        log.info("BeanFactoryPaymentController initialized with BeanFactory");
        this.paymentService = beanFactory.getBean("bit", PaymentService.class);
        log.info("Retrieved PaymentService implementation from BeanFactory: {}", paymentService.getClass().getSimpleName());
    }
}
