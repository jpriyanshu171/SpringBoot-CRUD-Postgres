package com.priyanshu.CRUD.service.serviceImpl;
import com.priyanshu.CRUD.entity.Student;
import com.priyanshu.CRUD.repository.StudentRepository;
import com.priyanshu.CRUD.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.Optional;

@Service
public class StudentServiceImpl implements StudentService {

        @Autowired // to inject the repository file
        private StudentRepository studentRepository;

        @Override
        public Student createStudent(Student s) {
                return studentRepository.save(s);
        }

        @Override
        public Student updateStudent(Long id, Student s) {
                Optional<Student> existingStudentOpt = studentRepository.findById(id);

                if (existingStudentOpt.isPresent()) {
                        Student existingStudent = existingStudentOpt.get();
                        existingStudent.setName(s.getName());
                        existingStudent.setEmail(s.getEmail());
                        existingStudent.setPhone(s.getPhone());
                        existingStudent.setCourse(s.getCourse());

                        return studentRepository.save(existingStudent);
                } else {
                        throw new RuntimeException("Student not found:" + id);
                }
        }

        @Override
        public void deleteStudent(Long id) {
                studentRepository.deleteById(id);
        }
}
