package test.pay.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import test.pay.model.Student;

import java.util.Optional;

public interface StudentRepository extends JpaRepository<Student, Long> {

    Optional<Student> findByEmail(String email);

    boolean existsByEmail(String email);
}
