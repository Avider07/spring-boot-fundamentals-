package org.example.ioc_container_1;

import org.springframework.stereotype.Component;

@Component    //this annotation is used to mark the class as a spring bean so that it can be managed by the spring ioc container
public class paymentService1 {

    public void processPayment() {
        System.out.println("Processing payment...");

    }
}
