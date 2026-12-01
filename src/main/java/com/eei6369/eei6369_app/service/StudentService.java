package com.eei6369.eei6369_app.service;

import com.eei6369.eei6369_app.entity.Student;
import com.eei6369.eei6369_app.repository.StudentRepository;
import java.util.List;
import org.springframework.stereotype.Service;



@Service
public class StudentService {

     private final StudentRepository repository;

    public StudentService(StudentRepository repository) {
        this.repository = repository;
    }

    // Create Student
    public Student createStudent(Student student) {
        return repository.save(student);
    }

    // Get All Students
    public List<Student> getAllStudents() {
        return repository.findAll();
    }

    // Get Student By ID
    public Student getStudentById(Long id) {
        return repository.findById(id)
                .orElseThrow(() ->
                    new RuntimeException("Student not found with ID: " + id));
    }

    // Update Student
    public Student updateStudent(Long id, Student updatedStudent) {

        Student student = getStudentById(id);

        student.setName(updatedStudent.getName());
        student.setEmail(updatedStudent.getEmail());
        student.setCourse(updatedStudent.getCourse());

        return repository.save(student);
    }

    // Delete Student
    public void deleteStudent(Long id) {
        Student student = getStudentById(id);
        repository.delete(student);
    }
    
}
