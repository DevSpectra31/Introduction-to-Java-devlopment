package com.example.DB_Authentication.respository;

import com.example.DB_Authentication.entity.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface RoleRepository  extends JpaRepository<Role,Long> {

   // Optional<Role> FindByName(String name);
}
