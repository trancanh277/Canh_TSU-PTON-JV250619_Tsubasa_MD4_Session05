package com.example.md4_session5.service;

import com.example.md4_session5.model.dto.InstructorDTO;
import com.example.md4_session5.model.entity.Instructor;
import com.example.md4_session5.repository.InstructorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InstructorService {
    @Autowired
    private InstructorRepository instructorRepository;
    @Autowired
    private DepartmentService departmentService;
    public List<Instructor> getAllInstructors(){
        return instructorRepository.findAll();
    }
    public Instructor save(InstructorDTO instructorDTO){
        return instructorRepository.save(convertInstructorDTOToInstructor(instructorDTO));
    }
    public  Instructor getInstructorById(Long id){
        return instructorRepository.findById(id).orElse(null);
    }
    public Instructor updateInstructor(InstructorDTO instructorDTO, Long id){
        Instructor instructor = getInstructorById(id);
        if(instructor != null){
            Instructor newInstructor = convertInstructorDTOToInstructor(instructorDTO);
            newInstructor.setId(instructor.getId());
            return instructorRepository.save(newInstructor);
        }else {
            return null;
        }
    }
    public boolean deleteInstructor(Long id){
        Instructor instructor = getInstructorById(id);
        if(instructor != null){
            instructorRepository.deleteById(id);
            return true;
        }else {
            return false;
        }
    }
    public Instructor convertInstructorDTOToInstructor(InstructorDTO instructorDTO) {
        Instructor instructor = Instructor.builder()
                .name(instructorDTO.getName())
                .email(instructorDTO.getEmail())
                .department(departmentService.getDepartmentById(instructorDTO.getDepartmentId()))
                .build();
        return instructor;
    }
}
