package com.example.DB_Authentication.service;

import com.example.DB_Authentication.entity.Role;
import com.example.DB_Authentication.respository.RoleRepository;
import org.springframework.stereotype.Service;

@Service
public class RoleService {

    private RoleRepository roleRepository;
    public RoleService(RoleRepository roleRepository){
        this.roleRepository=roleRepository;
    }

    public void AddRoles(Role role){
        System.out.println("name of role : " + role.getName());
        roleRepository.save(role);
    }
}
