package org.example.springbasics.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service("credit-card")
@Slf4j
@CustomPaymentQualifier(PaymentType.CREDIT_CARD)
public class CreditCardPaymentServiceImpl implements PaymentService{

    @Override
    public String pay(int amount, String mode, String sender, String receiver) {
        log.info("Processing credit card payment with amount: {}, sender: {}, receiver: {}", amount, sender, receiver);
        return "Payment of " + amount + " from " + sender + " to " + receiver + " using credit card successful.";
    }
}
