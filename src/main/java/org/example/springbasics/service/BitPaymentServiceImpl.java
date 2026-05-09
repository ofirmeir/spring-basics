package org.example.springbasics.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service("bit")
@Slf4j
@CustomPaymentQualifier(PaymentType.BIT)
public class BitPaymentServiceImpl implements PaymentService {
    @Override
    public String pay(int amount, String mode, String sender, String receiver) {
        log.info("Processing bit payment with amount: {}, sender: {}, receiver: {}", amount, sender, receiver);
        if(amount <= 0) {
            log.error("Invalid payment amount: {}", amount);
            throw new IllegalArgumentException("Amount must be greater than zero.");
        }
        return "Payment of " + amount + " from " + sender + " to " + receiver + " using bit payment successful.";
    }
}
