package auca.ac.rw.studentRegistration.Controller;

import auca.ac.rw.studentRegistration.model.Student;
import auca.ac.rw.studentRegistration.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/students")
@CrossOrigin(origins = "*")
public class StudentController {
    
    @Autowired
    private StudentService studentService;
    
    @GetMapping
    public List<Student> getAllStudents() {
        return studentService.getAllStudents();
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Student> getStudentById(@PathVariable Long id) {
        Optional<Student> student = studentService.getStudentById(id);
        return student.map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }
    
    @PostMapping
    public ResponseEntity<Student> createStudent(@RequestBody Student student) {
        if (studentService.existsByEmail(student.getEmail())) {
            return ResponseEntity.badRequest().build();
        }
        Student savedStudent = studentService.saveStudent(student);
        return ResponseEntity.ok(savedStudent);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<Student> updateStudent(@PathVariable Long id, @RequestBody Student student) {
        Optional<Student> existingStudent = studentService.getStudentById(id);
        if (existingStudent.isPresent()) {
            student.setId(id);
            Student updatedStudent = studentService.saveStudent(student);
            return ResponseEntity.ok(updatedStudent);
        }
        return ResponseEntity.notFound().build();
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStudent(@PathVariable Long id) {
        if (studentService.getStudentById(id).isPresent()) {
            studentService.deleteStudent(id);
            return ResponseEntity.ok().build();
        }
        return ResponseEntity.notFound().build();
    }
}

// Security: Implement authentication
// Chore: Clean up unused imports
// Chore: Update Maven dependencies // CI/CD: Update Maven dependencies
// Chore: Clean up unused imports
// Style: Apply consistent coding standards
// Chore: Clean up unused imports
// Test: Add automated testing pipeline // CI/CD: Add automated testing pipeline
// CI/CD: Update build configuration
// CI/CD: Update build configuration
// Refactor: Extract common utility methods
// Fix: Resolve database connection issues
// Fix: Resolve database connection issues
// Test: Add automated testing pipeline // CI/CD: Add automated testing pipeline
// Performance: Optimize database indexing
// Test: Add unit tests for student service
// Documentation: Add README with setup instructions
// Documentation: Add README with setup instructions
// Documentation: Update API documentation
// Fix: Resolve database connection issues
// Chore: Clean up unused imports