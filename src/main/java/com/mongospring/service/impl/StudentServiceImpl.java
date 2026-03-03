package com.mongospring.service.impl;

import com.mongospring.entity.Student;
import com.mongospring.repository.StudentRepository;
import com.mongospring.service.StudentService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;

    @Override
    public void saveStudent(Student student) {
        studentRepository.save(student);
    }
}
