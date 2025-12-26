package com.example.md4_session5.controller;

import com.example.md4_session5.model.dto.StudentDTO;
import com.example.md4_session5.model.entity.Student;
import com.example.md4_session5.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {
    @Autowired
    private StudentService studentService;

    @GetMapping
    public ResponseEntity<List<Student>> getAllStudents(){
        return new ResponseEntity<>(studentService.getAllStudents(), HttpStatus.OK);

    }
    @PostMapping("/add")
    public ResponseEntity<Student> addStudent(@RequestBody StudentDTO studentDTO){
        return new ResponseEntity<>(studentService.save(studentDTO), HttpStatus.CREATED);
    }
    @GetMapping("/edit/{id}")
    public ResponseEntity<Student> updateStudentById(@PathVariable Long id, @RequestBody StudentDTO studentDTO){
        Student updatedStudent = studentService.updateStudent(studentDTO, id);
        return ResponseEntity.ok(updatedStudent);

    }
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteStudentById(@PathVariable Long id) {
        boolean isDeleted = studentService.deleteStudent(id);
        if (isDeleted) {
            return new ResponseEntity<>("Delete successfully", HttpStatus.OK);
        } else {
            return new ResponseEntity<>("Student not found", HttpStatus.NOT_FOUND);
        }
    }
}
