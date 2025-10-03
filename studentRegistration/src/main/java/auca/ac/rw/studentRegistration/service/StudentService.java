package auca.ac.rw.studentRegistration.service;

import auca.ac.rw.studentRegistration.model.Student;
import auca.ac.rw.studentRegistration.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {
    
    @Autowired
    private StudentRepository studentRepository;
    
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }
    
    public Optional<Student> getStudentById(Long id) {
        return studentRepository.findById(id);
    }
    
    public Student saveStudent(Student student) {
        return studentRepository.save(student);
    }
    
    public void deleteStudent(Long id) {
        studentRepository.deleteById(id);
    }
    
    public boolean existsByEmail(String email) {
        return studentRepository.existsByEmail(email);
    }
    
    public Optional<Student> findByEmail(String email) {
        return studentRepository.findByEmail(email);
    }
}

// CI/CD: Update build configuration
// Test: Add unit tests for student service
// Fix: Resolve database connection issues
// Chore: Clean up unused imports
// Test: Add integration tests
// Feature: Implement student search functionality
// Feature: Implement student search functionality
// Test: Add automated testing pipeline // CI/CD: Add automated testing pipeline