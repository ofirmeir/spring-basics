package org.example.springbasics.service;

public interface PaymentService {
    String pay(int amount, String mode, String sender, String receiver);
}
