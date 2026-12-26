package org.example;


import org.example.ioc_container.appConfig;
import org.example.ioc_container_1.appConfig1;
import org.example.ioc_container_1.orderservie1;
import org.example.ioc_container_1.paymentService1;
import org.example.ioc_container.paymentService;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {


       // ApplicationContext context=new AnnotationConfigApplicationContext(appConfig.class); //meaning start spring ioc container with annotation based configuration

//        orderservie orderService=context.getBean(orderservie.class); //this will return the instance of orderService class which is managed by spring ioc container ,as we passed the metadata of orderSerivve clas to getBean method
//
//        orderService.placeOrder();
//
//       paymentService paymentService=context.getBean(paymentService.class);
//        paymentService.processPayment();


         ApplicationContext context=new AnnotationConfigApplicationContext(appConfig1.class); //meaning start spring ioc container with annotation based configuration

        orderservie1 orderService=context.getBean(orderservie1.class); //this will return the instance of orderService class which is managed by spring ioc container ,as we passed the metadata of orderSerivve clas to getBean method

        orderservie1 orderService1=context.getBean(orderservie1.class);


        //bean gets created only once in spring ioc container and it is singleton by default , so both orderService and orderService1 will point to the same instance of orderservie1 class which is managed by spring ioc container
        if (orderService == orderService1) {
            System.out.println("Both are same instances ");
        } else {
            System.out.println("Both are different instances");
        }

        //orderService.placeOrder();


    }





}