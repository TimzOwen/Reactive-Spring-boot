package com.timzowen.reactive_app.service.impl;

import com.timzowen.reactive_app.domain.Student;
import com.timzowen.reactive_app.repository.StudentRepository;
import com.timzowen.reactive_app.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;

    public Mono<Student> saveStudent(Student student) {
        return studentRepository.save(student);
    }

    public Flux<Student> findAllStudents() {
        return studentRepository.findAll();
    }

    public Mono<Student> findStudentById(Integer id) {
        return studentRepository.findById(id);
    }

}
