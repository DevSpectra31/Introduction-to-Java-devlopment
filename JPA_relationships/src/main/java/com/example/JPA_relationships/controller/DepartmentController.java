package com.example.JPA_relationships.controller;


import com.example.JPA_relationships.model.Department;
import com.example.JPA_relationships.service.DepartmentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/departments")
public class DepartmentController {

    private DepartmentService departmentService;
    public DepartmentController(DepartmentService departmentService){
        this.departmentService=departmentService;
    }

    @PostMapping
    public ResponseEntity<String> createDeapartment(@RequestBody Department department){
        departmentService.createDepartment(department);
        return ResponseEntity.ok("department created successfully");
    }
    @PostMapping("/withstudent")
    public ResponseEntity<String> createDeapartmentwithStudent(@RequestBody Department department,@RequestParam String StudentName){
        departmentService.createDepartmentWithStudent(department,StudentName);
        return ResponseEntity.ok("department created successfully");
    }

    @GetMapping("/{id}")
    public ResponseEntity<Department> getDepartmentByid(@PathVariable long id){
        Department department = departmentService.getDepartmentById(id);
        if (department == null){
           return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(department);
    }

}
