package org.example.ioc_container;

import org.springframework.stereotype.Component;

@Component
// this is a interface
public class paymentService {

    public void processPayment() {
        System.out.println("Processing payment...");

    }
}
