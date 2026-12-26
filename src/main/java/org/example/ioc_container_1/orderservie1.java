package org.example.ioc_container_1;

import org.example.ioc_container_1.paymentService1;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;


//  @Scope("singleton") //this is the default scope of the spring bean , it means that only one instance of the bean will be created and shared across the application ,  it does eager initialization of the bean , it means that the bean will be created when the spring ioc container is started

@Scope("prototype") //this means that a new instance of the bean will be created every time it is requested from the spring ioc container,  it does lazy initialization of the bean , it means that the bean will be created only when it is requested from the spring ioc container
@Component
public class orderservie1 {

    //@Autowired

    private org.example.ioc_container_1.paymentService1 paymentService;   //it is a interfae so ther should be a way to tell spring which implmentation to use for thsi interface , so we can use @primary annotation on the implementation class to tell spring to use that implementation class for this interface when injecting it into this class and  @qualifier annotation on the implementation class to tell spring to use that implementation class for this interface when injecting it into this class

    @Autowired //it is known as constructor injection , it is a good approach as it makes the class immutable and easier to test and also supports the final keyword for the dependencies.
    // it tells spring to inject the paymentService bean into this constructor when creating an instance of orderServie
   public orderservie1(org.example.ioc_container_1.paymentService1 paymentService){
        this.paymentService=paymentService;
    }
    public void placeOrder() {

paymentService.processPayment();
        System.out.println("Placing order...");
    }

}
