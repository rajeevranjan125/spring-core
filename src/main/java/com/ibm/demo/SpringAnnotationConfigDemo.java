package com.ibm.demo;

import com.ibm.demo.model.Employee;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.AbstractApplicationContext;

public class SpringAnnotationConfigDemo {

    public static void main(String[] args) {

        System.out.println("start");
        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);

        Employee emp= context.getBean(Employee.class);

        System.out.println(emp.toString());

        ((AbstractApplicationContext)context).close();

        System.out.println("end");
    }
}
