package org.example.ioc_container;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;



@Component
public class orderServie {

    //@Autowired , if we use autowire here , then it is known as field iinjection as it is a bad approach

    private org.example.ioc_container.paymentService paymentService;

    @Autowired //it is known as constructor injection , it is a good approach as it makes the class immutable and easier to test and also supports the final keyword for the dependencies.
    // it tells spring to inject the paymentService bean into this constructor when creating an instance of orderServie
   public orderServie(org.example.ioc_container.paymentService paymentService){
        this.paymentService=paymentService;
    }
    public void placeOrder() {

paymentService.processPayment();
        System.out.println("Placing order...");
    }

}
