package com.spring.main;



import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.spring.model.Address;
import com.spring.model.Employee;

public class Main {

    public static void main(String[] args) {

        ApplicationContext context =new AnnotationConfigApplicationContext("com.spring.model");
        
        
        Address a1 = context.getBean("address", Address.class);
        a1.setCity("Noida");
        a1.setState("UP");
        System.out.println(a1);
        
        Employee e1 = context.getBean("employee",Employee.class);
        e1.setId(101);
        e1.setName("Krishna");
        e1.setGender("Male");
        e1.setAddress(a1);
        System.out.println(e1);
        
        

    }
}