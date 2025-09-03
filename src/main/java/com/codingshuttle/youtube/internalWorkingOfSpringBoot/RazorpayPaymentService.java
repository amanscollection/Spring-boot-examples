package com.codingshuttle.youtube.internalWorkingOfSpringBoot;

import org.springframework.stereotype.Component;

import java.sql.SQLOutput;
import java.util.Collections;

@Component
public class RazorpayPaymentService {

    public String pay() {
        String payment = "Razorpay Payment";
        System.out.println("Payment From: " + payment);
        return payment;


    }
}
