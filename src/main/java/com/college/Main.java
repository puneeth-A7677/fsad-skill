package com.college;

import com.college.config.AppConfig;
import com.college.model.Student;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
    public static void main(String[] args) {
        // Load the Spring IoC container using pure Java configuration
        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);

        // Retrieve the Student bean
        Student student = context.getBean(Student.class);

        // Print details to verify Autowiring inside the Student bean
        System.out.println("--- Student Details ---");
        System.out.println(student);
        System.out.println("\n--- Extracted Certification Details ---");
        System.out.println(student.getCertification());
    }
}
