package com.timzowen.reactive_app.controller;

import com.timzowen.reactive_app.domain.Student;
import com.timzowen.reactive_app.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/v1/students")
@RequiredArgsConstructor
public class StudentController {

    private final StudentService studentService;

    @PostMapping("/save")
    public Mono<Student> saveStudent(@RequestBody Student student) {
        return studentService.saveStudent(student);
    }

    @GetMapping("/get/{id}")
    public Mono<Student> findStudentById(@PathVariable Integer id) {
        return studentService.findStudentById(id);
    }

    @GetMapping("/all")
    public Flux<Student> findAllStudents(){
        return studentService.findAllStudents();
    }

}
