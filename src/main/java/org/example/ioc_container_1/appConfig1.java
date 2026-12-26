package org.example.ioc_container_1;


import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan("org.example.ioc_container_1")   //this is used to specify our ioc container that serach @component annotaion calss for the spring beans in the specified package and register them in the spring ioc container
public class appConfig1 {

    //we can create bean using two ways in spring ioc container
    //1. using @component annotation on the class
    //2. using @bean annotation on the method in the configuration class

    //@bean annotation is used to create a bean in the spring ioc container using a method in the configuration class . its useful when our constructor has parameters in it to create the obkect of the class
}
