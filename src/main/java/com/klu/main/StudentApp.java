package com.klu.main;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.klu.bean.Student;

public class StudentApp {

    public static void main(String[] args) {

        ApplicationContext context =
                new ClassPathXmlApplicationContext("applicationContext.xml");

        // Constructor Injection
        Student s1 = (Student) context.getBean("student1");
        System.out.println("Constructor Injection:");
        s1.display();

        // Setter Injection
        Student s2 = (Student) context.getBean("student2");
        System.out.println("Setter Injection:");
        s2.display();
    }
}