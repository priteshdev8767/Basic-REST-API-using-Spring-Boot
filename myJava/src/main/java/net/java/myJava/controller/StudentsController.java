package net.java.myJava.controller;

import net.java.myJava.bean.Students;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class StudentsController {
    @GetMapping("students")
    public Students getStudents(){
        Students students = new Students(
                "Pritesh",
                5000,
                "Java Developer",
                3,
                "Patil",
                10112345
    );

        return students;
    }

}
