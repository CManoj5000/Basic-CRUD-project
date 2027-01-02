package com.example.demo.Service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.example.demo.DTO.StudentDTO;
import com.example.demo.DTO.StudentRequestDTO;
import com.example.demo.Entity.IDCard;
import com.example.demo.Entity.Student;
import com.example.demo.Exceptions.StudentNotFoundException;
import com.example.demo.Repository.Repo;

@Service
public class StudentService {

    private final Repo repo;

    public StudentService(Repo repo) {
        this.repo = repo;
    }

    // Convert Student Entity into StudentDTO
    private StudentDTO convertToDTO(Student student) {
        return new StudentDTO(
                student.getId(),
                student.getName(),
                student.getBranch(),
                student.getPhone_no(),
                student.getEmail()
        );
    }

    // Get all students with pagination
    public Page<StudentDTO> getAllStudents(Pageable pageable) {

        Page<Student> studentPage = repo.findAll(pageable);

        return studentPage.map(this::convertToDTO);
    }

    // Get student by ID
    public StudentDTO getStudentById(int id) {

        Student student = repo.findById(id)
                .orElseThrow(() ->
                        new StudentNotFoundException(
                                "Student not found with id: " + id));

        return convertToDTO(student);
    }

    // Create student
    public StudentDTO createStudent(StudentRequestDTO student) {

    Student newStudent = new Student();

    newStudent.setName(student.getName());
    newStudent.setPhone_no(student.getPhone_no());
    newStudent.setEmail(student.getEmail());
    newStudent.setBranch(student.getBranch());

    Student savedStudent = repo.save(newStudent);

    return convertToDTO(savedStudent);
}

//Assign IDCard to Student
    public StudentDTO assignIDCardToStudent(int studentId, Long idCardId) {
        Student student = repo.findById(studentId)
                .orElseThrow(() ->
                        new StudentNotFoundException(
                                "Student not found with id: " + studentId));

        student.setIdCard(new IDCard());
        student.getIdCard().setId(idCardId);

        Student updatedStudent = repo.save(student);

        return convertToDTO(updatedStudent);
    }
    // Update student
    public StudentDTO updateStudent(
            int id, StudentRequestDTO updatedStudent) {

        Student existingStudent = repo.findById(id)
                .orElseThrow(() ->
                        new StudentNotFoundException(
                                "Student not found with id: " + id));

        existingStudent.setName(updatedStudent.getName());
        existingStudent.setEmail(updatedStudent.getEmail());
        existingStudent.setBranch(updatedStudent.getBranch());
        existingStudent.setPhone_no(updatedStudent.getPhone_no());

        Student savedStudent = repo.save(existingStudent);

        return convertToDTO(savedStudent);
    }

    // Delete student
    public boolean deleteStudent(int id) {

        if (!repo.existsById(id)) {
            return false;
        }

        repo.deleteById(id);
        return true;
    }

    public StudentDTO assignIdCardToStudent(Integer studentId, Long idCardId) {
        throw new UnsupportedOperationException("Not supported yet.");
    }
}