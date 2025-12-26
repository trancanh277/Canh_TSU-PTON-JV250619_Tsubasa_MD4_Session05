package com.example.md4_session5.service;

import com.example.md4_session5.model.dto.StudentDTO;
import com.example.md4_session5.model.entity.Student;
import com.example.md4_session5.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {
    @Autowired
    private StudentRepository studentRepository;

    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }
    public Student save(StudentDTO studentDTO){
        return studentRepository.save(convertStudentDTOToStudent(studentDTO));
    }
    public Student getStudentById(Long id){
        return studentRepository.findById(id).orElse(null);
    }
    public Student updateStudent(StudentDTO studentDTO, Long id) {
        Student student = getStudentById(id);
        if (student != null) {
            Student newStudent = convertStudentDTOToStudent(studentDTO);
            newStudent.setId(student.getId());
            return studentRepository.save(newStudent);
        } else {
            return null;
        }
    }
    public boolean deleteStudent(Long id){
        Student student = getStudentById(id);
        if(student != null){
            studentRepository.deleteById(id);
            return true;
        }else {
            return false;
        }
    }
    public Student convertStudentDTOToStudent(StudentDTO studentDTO){
        Student student = Student.builder()
                .name(studentDTO.getName())
                .email(studentDTO.getEmail())
                .phoneNumber(studentDTO.getPhoneNumber())
                .build();
        return student;
    }
}
