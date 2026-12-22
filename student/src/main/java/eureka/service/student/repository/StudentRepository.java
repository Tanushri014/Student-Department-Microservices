package eureka.service.student.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import eureka.service.student.entity.Student;

public interface StudentRepository extends JpaRepository<Student, Long> {
    Optional<Student> findByEmail(String email);
    boolean existsByEmail(String email);
    boolean existsByDeptId(Long deptId);
}