package com.example.md4_session5.service;

import com.example.md4_session5.model.dto.CourseDTO;
import com.example.md4_session5.model.entity.Course;
import com.example.md4_session5.repository.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseService {
    @Autowired
    private CourseRepository courseRepository;

    public List<Course> getAllCourses() {
        return courseRepository.findAll();
    }
    public Course getCourseById(Long id){
        return courseRepository.findById(id).orElse(null);
    }
    public Course save(CourseDTO courseDTO){
        return courseRepository.save(convertCourseDTOToCourse(courseDTO));
    }

    public Course updateCourse(CourseDTO courseDTO, Long id){
        Course course = getCourseById(id);
        if(course != null){
            Course newCourse = convertCourseDTOToCourse(courseDTO);
            newCourse.setId(course.getId());
            return courseRepository.save(newCourse);
        }else {
            return null;
        }
    }
    public  boolean delete(Long id) {
        Course course = getCourseById(id);
        if (course != null) {
            courseRepository.deleteById(id);
            return true;
        } else {
            return false;
        }
    }
    public Course convertCourseDTOToCourse(CourseDTO courseDTO){
        Course course = Course.builder()
                .courseName(courseDTO.getCourseName())
                .description(courseDTO.getDescription())
                .duration(courseDTO.getDuration())
                .build();
        return course;
    }
}
