package com.example.md4_session5.service;

import com.example.md4_session5.model.dto.DepartmentDTO;
import com.example.md4_session5.model.entity.Department;
import com.example.md4_session5.repository.DepartmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DepartmentService {
    @Autowired
    private DepartmentRepository departmentRepository;

    public List<Department> getAllDepartments() {
        return departmentRepository.findAll();
    }

    public Department save (DepartmentDTO departmentDTO){
        return departmentRepository.save(convertDepartmentDTOToDepartment(departmentDTO));

    }
    public Department getDepartmentById(Long id){
        return departmentRepository.findById(id).orElse(null);
    }
    public Department updateDepartment(DepartmentDTO departmentDTO, Long id){
        Department department = getDepartmentById(id);
        if(department != null){
            Department newDepartment = convertDepartmentDTOToDepartment(departmentDTO);
            newDepartment.setId(department.getId());
            return departmentRepository.save(newDepartment);
        }else {
            return null;
        }
    }
    public String deleteDepartment(Long id){
        Department department = getDepartmentById(id);
        if(department != null){
            departmentRepository.deleteById(id);
            return "Delete successfully";
        }else {
            return "Department not found";
        }
    }

    public Department convertDepartmentDTOToDepartment(DepartmentDTO departmentDTO){
        Department department = Department.builder()
                .departmentName(departmentDTO.getDepartmentName())
                .description(departmentDTO.getDescription())
                .build();
        return department;
    }
}
