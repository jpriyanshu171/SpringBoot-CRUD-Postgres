package com.priyanshu.CRUD.repository;

import com.priyanshu.CRUD.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface StudentRepository extends JpaRepository<Student,Long> { // first parameter= entity class 2nd parameter= primary key datatype
}
