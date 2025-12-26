package com.example.md4_session5.controller;

import com.example.md4_session5.model.dto.DepartmentDTO;
import com.example.md4_session5.model.entity.Department;
import com.example.md4_session5.service.DepartmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/departments")
public class DepartmentController {
    @Autowired
    private DepartmentService departmentService;

    @GetMapping
    public ResponseEntity<List<Department>> getAllDepartments(){
        return new ResponseEntity<>(departmentService.getAllDepartments(), HttpStatus.OK);
    }
    @PostMapping("/add")
    public ResponseEntity<Department> addDepartment(@RequestBody DepartmentDTO departmentDTO){
        return new ResponseEntity<>(departmentService.save(departmentDTO), HttpStatus.CREATED);
    }
    @PutMapping("/update/{id}")
    public ResponseEntity<Department> updateDepartment(@PathVariable Long id, @RequestBody DepartmentDTO departmentDTO){
        Department updatedDepartment = departmentService.updateDepartment(departmentDTO, id);
        return  ResponseEntity.ok(updatedDepartment);
    }
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteDepartment(@PathVariable Long id){
        return new ResponseEntity<>(departmentService.deleteDepartment(id), HttpStatus.OK);

    }
}
