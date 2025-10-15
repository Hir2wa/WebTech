package auca.ac.rw.studentRegistration.repository;

import auca.ac.rw.studentRegistration.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {
    Optional<Student> findByEmail(String email);
    boolean existsByEmail(String email);
}

// Performance: Optimize database indexing
// Chore: Update Maven dependencies // CI/CD: Update Maven dependencies
// Test: Add unit tests for student service
// Documentation: Add README with setup instructions
// Test: Add unit tests for student service
// Documentation: Add README with setup instructions
// Refactor: Optimize database queries
// CI/CD: Update build configuration
// Fix: Resolve database connection issues