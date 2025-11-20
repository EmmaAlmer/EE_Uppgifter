package com.emmaalmer.lecture.one.architecture.controller;

import com.emmaalmer.lecture.one.architecture.service.StudentService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class StudentController {
    private final StudentService studentService ; // interface
    public StudentController (StudentService studentService ) {
        this.studentService = studentService;
    }
    @GetMapping("/student")
    public String getStudent() {
        return studentService.getStudentInfo (1L);
    }
}
