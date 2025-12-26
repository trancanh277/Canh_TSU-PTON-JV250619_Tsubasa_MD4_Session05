package com.example.md4_session5.controller;

import com.example.md4_session5.model.dto.CourseDTO;
import com.example.md4_session5.model.entity.Course;
import com.example.md4_session5.service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/courses")
public class CourseController {
    @Autowired
    private CourseService courseService;

    @GetMapping
    public ResponseEntity<List<Course>> getAllCourses(){
        return new ResponseEntity<>(courseService.getAllCourses(), HttpStatus.OK);
    }
    @PostMapping("/add")
    public ResponseEntity<Course> addCourse(@RequestBody CourseDTO courseDTO){
        return new ResponseEntity<>(courseService.save(courseDTO), HttpStatus.CREATED);
    }
    @PutMapping("/edit/{id}")
    public ResponseEntity<Course> updateCourse(@RequestBody CourseDTO courseDTO, @PathVariable Long id) {
        return new ResponseEntity<>(courseService.updateCourse(courseDTO, id), HttpStatus.OK);
    }
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteCourse(@PathVariable Long id) {
        boolean result = courseService.delete(id);
        if (result) {
            return new ResponseEntity<>("Delete successfully", HttpStatus.OK);
        } else {
            return new ResponseEntity<>("Course not found", HttpStatus.NOT_FOUND);
        }
    }
}
