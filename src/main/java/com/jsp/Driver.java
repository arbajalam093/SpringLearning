package com.jsp;


import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Driver {
    public static void main(String[] args) {
        // ConfigurableApplicationContext it is interface provide the extra feature
        ConfigurableApplicationContext context=new ClassPathXmlApplicationContext( "config.xml");
        Person person=(Person) context.getBean("person");
        person.a1();
        context.close();
        System.out.println("container close");
    }
}
