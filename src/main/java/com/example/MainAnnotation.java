package com.example;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class MainAnnotation {

    public static void main(String[] args) {

        ApplicationContext context =
                new AnnotationConfigApplicationContext(AppConfig.class);

        Student student = context.getBean(Student.class);

        // Manually setting values
        student.setStudentId(2400031647L);
        student.setName("Sujitha Reddy Puchalapalli");
        student.setCourse("CSE");
        student.setYear(2);

        student.display();
    }
}
