package test.pay.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import lombok.RequiredArgsConstructor;
import test.pay.exception.DuplicateResourceException;
import test.pay.exception.ResourceNotFoundException;
import test.pay.model.Student;
import test.pay.repository.StudentRepository;

@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;

    @Override
    @Transactional
    public Student createStudent(Student student) {
        if (studentRepository.existsByEmail(student.getEmail())) {
            throw new DuplicateResourceException(
                    "A student with email '" + student.getEmail() + "' already exists.");
        }
        return studentRepository.save(student);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Student getStudentById(Long id) {
        return studentRepository.findById(id)
                .orElseThrow(() -> ResourceNotFoundException.forStudent(id));
    }

    @Override
    @Transactional
    public Student updateStudent(Long id, Student updatedStudent) {
        Student existing = studentRepository.findById(id)
                .orElseThrow(() -> ResourceNotFoundException.forStudent(id));

        if (updatedStudent.getEmail() != null
                && !updatedStudent.getEmail().equals(existing.getEmail())
                && studentRepository.existsByEmail(updatedStudent.getEmail())) {
            throw new DuplicateResourceException(
                    "A student with email '" + updatedStudent.getEmail() + "' already exists.");
        }

        existing.setName(updatedStudent.getName());
        existing.setEmail(updatedStudent.getEmail());
        return studentRepository.save(existing);
    }

    @Override
    @Transactional
    public Student patchStudent(Long id, Student partialStudent) {
        Student existing = studentRepository.findById(id)
                .orElseThrow(() -> ResourceNotFoundException.forStudent(id));

        if (partialStudent.getName() != null && !partialStudent.getName().isBlank()) {
            existing.setName(partialStudent.getName());
        }

        if (partialStudent.getEmail() != null && !partialStudent.getEmail().isBlank()) {
            if (!partialStudent.getEmail().equals(existing.getEmail())
                    && studentRepository.existsByEmail(partialStudent.getEmail())) {
                throw new DuplicateResourceException(
                        "A student with email '" + partialStudent.getEmail() + "' already exists.");
            }
            existing.setEmail(partialStudent.getEmail());
        }

        return studentRepository.save(existing);
    }
    
    
    @Override
    @Transactional
    public void deleteStudent(Long id) {
        if (!studentRepository.existsById(id)) {
            throw ResourceNotFoundException.forStudent(id);
        }
        studentRepository.deleteById(id);
    }
}
