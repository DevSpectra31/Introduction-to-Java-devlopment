package com.example.Cascding_in_jpa_and_lazy_loading.controller;

import com.example.Cascding_in_jpa_and_lazy_loading.model.Department;
import com.example.Cascding_in_jpa_and_lazy_loading.service.DepartmentService;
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
    public ResponseEntity<String> createStudent(@RequestBody Department department){
        departmentService.SaveDepartment(department);

        return ResponseEntity.ok("department created");
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteDepartment(@PathVariable long id){
        departmentService.deleteDepartment(id);
        return ResponseEntity.ok("department deleted");
    }
    @GetMapping("/{id}")
    public ResponseEntity<Department> getDepartment(@PathVariable long id){
      return ResponseEntity.ok( departmentService.GetDepartment(id));
    }
}
