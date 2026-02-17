package com.docker.springboot.docker_project.service;

import com.docker.springboot.docker_project.model.Student;
import com.docker.springboot.docker_project.repo.StudentRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    @Autowired
    StudentRepo repo;

    public List<Student> getAllStudents(Student student) {
        return repo.findAll();
    }

    public Student addStudent(Student student) {
        return repo.save(student);
    }
}
