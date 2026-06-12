package com.ibm.demo;

import com.ibm.demo.model.Employee;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {

    @Bean
    public Employee getEmployee(){
        return new Employee(1,"Rahul",15900);
    }
}
