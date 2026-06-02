package com.example.demo.service;

import com.example.demo.dto.StudentRequest;
import com.example.demo.entity.Student;

import java.util.List;

public interface StudentService {

    List<Student> listAll();

    Student getById(Long id);

    Student create(StudentRequest request);

    Student update(Long id, StudentRequest request);

    void delete(Long id);
}
