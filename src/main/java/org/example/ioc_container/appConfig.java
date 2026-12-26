package org.example.ioc_container;


import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan("org.example")   //this is used to specify our ioc container that serach @component annotaion calss for the spring beans in the specified package and register them in the spring ioc container
public class appConfig {
}
