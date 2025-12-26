package com.example.md4_session5.service;

import com.example.md4_session5.model.dto.EnrollmentDTO;
import com.example.md4_session5.model.entity.Course;
import com.example.md4_session5.model.entity.Enrollment;
import com.example.md4_session5.repository.EnrollmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EnrollmentService {
    @Autowired
    private StudentService studentService;
    @Autowired
    private CourseService courseService;
    @Autowired
    private EnrollmentRepository enrollmentRepository;

    public List<Enrollment> getAllEnrollments() {
        return enrollmentRepository.findAll();
    }
    public Enrollment getEnrollmentById(Long id) {
        return enrollmentRepository.findById(id).orElse(null);
    }
    public Enrollment save(EnrollmentDTO enrollmentDTO){
        return 	enrollmentRepository.save(convertEnrollmentDTOToEnrollment(enrollmentDTO));
    }
    public Enrollment updateEnrollment(EnrollmentDTO enrollmentDTO, Long id){
        Enrollment enrollment = getEnrollmentById(id);
        if(enrollment != null){
            Enrollment newEnrollment = convertEnrollmentDTOToEnrollment(enrollmentDTO);
            newEnrollment.setId(enrollment.getId());
            return enrollmentRepository.save(newEnrollment);
        }else {
            return null;
        }
    }
    public  String delete(Long id) {
        Enrollment enrollment = getEnrollmentById(id);
        if (enrollment != null) {
            enrollmentRepository.deleteById(id);
            return "Delete successfully";
        } else {
            return "Enrollment not found";
        }
    }
    public Enrollment convertEnrollmentDTOToEnrollment(EnrollmentDTO enrollmentDTO){
        return Enrollment.builder()
                .student(studentService.getStudentById(enrollmentDTO.getStudentId()))
                .course(courseService.getCourseById(enrollmentDTO.getCourseId()))
                .build();
    }
}
