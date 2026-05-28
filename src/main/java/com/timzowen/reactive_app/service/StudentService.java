package com.timzowen.reactive_app.service;

import com.timzowen.reactive_app.domain.Student;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface StudentService {

    Mono<Student> saveStudent(Student student);

    Flux<Student> findAllStudents();

    Mono<Student> findStudentById(Integer id);

}
