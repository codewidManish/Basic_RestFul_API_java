package test.pay.service;

import java.util.List;

import test.pay.model.Student;

public interface StudentService {

    Student createStudent(Student student);

    List<Student> getAllStudents();

    Student getStudentById(Long id);

    Student updateStudent(Long id, Student updatedStudent);

    Student patchStudent(Long id, Student partialStudent);

    void deleteStudent(Long id);
}