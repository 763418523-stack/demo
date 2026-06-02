package com.example.demo.service.impl;

import com.example.demo.dto.StudentRequest;
import com.example.demo.entity.Student;
import com.example.demo.exception.BusinessException;
import com.example.demo.mapper.StudentMapper;
import com.example.demo.service.StudentService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentServiceImpl implements StudentService {

    private final StudentMapper studentMapper;

    public StudentServiceImpl(StudentMapper studentMapper) {
        this.studentMapper = studentMapper;
    }

    @Override
    public List<Student> listAll() {
        return studentMapper.findAll();
    }

    @Override
    public Student getById(Long id) {
        Student student = studentMapper.findById(id);
        if (student == null) {
            throw new BusinessException("student not found, id=" + id);
        }
        return student;
    }

    @Override
    public Student create(StudentRequest request) {
        Student student = buildStudent(null, request);
        studentMapper.insert(student);
        return student;
    }

    @Override
    public Student update(Long id, StudentRequest request) {
        getById(id);
        Student student = buildStudent(id, request);
        studentMapper.update(student);
        return studentMapper.findById(id);
    }

    @Override
    public void delete(Long id) {
        getById(id);
        studentMapper.deleteById(id);
    }

    private Student buildStudent(Long id, StudentRequest request) {
        Student student = new Student();
        student.setId(id);
        student.setName(request.getName());
        student.setAge(request.getAge());
        student.setGender(request.getGender());
        student.setClassName(request.getClassName());
        return student;
    }
}
