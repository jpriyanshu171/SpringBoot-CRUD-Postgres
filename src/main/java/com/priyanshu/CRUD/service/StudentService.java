package com.priyanshu.CRUD.service;

import com.priyanshu.CRUD.entity.Student;

public interface StudentService {

        public Student createStudent(Student s);
        public Student updateStudent(Long id, Student s);
        public void deleteStudent(Long id);
}
