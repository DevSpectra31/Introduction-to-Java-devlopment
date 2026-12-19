package com.example.DB_Authentication.controller;

import com.example.DB_Authentication.entity.Role;
import com.example.DB_Authentication.service.RoleService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/roles")
public class RoleController {
    private RoleService roleService;
    public RoleController(RoleService roleService){
        this.roleService=roleService;
    }
    @PostMapping
    public ResponseEntity<String > Addrole(@RequestBody Role role){
        roleService.AddRoles(role);

        return ResponseEntity.ok("role saved");
    }
}
