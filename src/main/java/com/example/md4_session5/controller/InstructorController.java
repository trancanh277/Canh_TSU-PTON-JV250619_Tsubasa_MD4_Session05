package com.example.md4_session5.controller;

import com.example.md4_session5.model.dto.InstructorDTO;
import com.example.md4_session5.model.entity.Instructor;
import com.example.md4_session5.service.InstructorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/instructors")
public class InstructorController {
    @Autowired
    private InstructorService instructorService;
    @GetMapping
    public ResponseEntity<List<Instructor>> getAllInstructors(){
        return new ResponseEntity<List<Instructor>>(instructorService.getAllInstructors(), HttpStatus.OK);
    }
    @PostMapping("/add")
    public ResponseEntity<Instructor> addInstructor(@RequestBody InstructorDTO instructorDTO){
        return new ResponseEntity<Instructor>(instructorService.save(instructorDTO), HttpStatus.CREATED);
    }
    @PutMapping("/edit/{id}")
    public ResponseEntity<Instructor> editInstructor(@PathVariable Long id, @RequestBody InstructorDTO instructorDTO) {
        Instructor updatedInstructor = instructorService.updateInstructor(instructorDTO, id);
        return ResponseEntity.ok(updatedInstructor);
    }
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteInstructor(@PathVariable Long id) {
        boolean isDeleted = instructorService.deleteInstructor(id);
        if (isDeleted) {
            return new ResponseEntity<String>("Delete successfully", HttpStatus.OK);
        } else {
            return new ResponseEntity<String>("Instructor not found", HttpStatus.NOT_FOUND);
        }
    }
}
