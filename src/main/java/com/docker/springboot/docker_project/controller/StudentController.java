package com.docker.springboot.docker_project.controller;

import com.docker.springboot.docker_project.model.Student;
import com.docker.springboot.docker_project.repo.StudentRepo;
import com.docker.springboot.docker_project.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class StudentController {

    @Autowired
    StudentService service;

    @GetMapping("/getStudents")
    public List<Student> getAllStudents(@PathVariable Student student) {
        return service.getAllStudents(student);
    }

    @PostMapping("/add")
    public Student addStudent(@RequestBody Student student) {
        return service.addStudent(student);
    }


}
