package com.priyanshu.CRUD.controller;

import com.priyanshu.CRUD.entity.Student;
import com.priyanshu.CRUD.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/student")
public class StudentController {

        @Autowired // dependency injection
        private StudentService studentService;

        //create student
        @PostMapping("/create")
        public Student createStudent(@RequestBody Student student) {
                return studentService.createStudent(student);
        }

        //update student
        @PutMapping("/update/{id}")
        public Student updateStudent(@PathVariable Long id, @RequestBody Student student) {
                return studentService.updateStudent(id, student);
        }

        //delete student
        @DeleteMapping("/delete/{id}")
        public void deleteStudent(@PathVariable Long id) {
                studentService.deleteStudent(id);
        }



}
