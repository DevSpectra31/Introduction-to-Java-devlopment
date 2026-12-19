package com.example.DB_Authentication.service;

import com.example.DB_Authentication.dto.UserRegisterRequestDto;
import com.example.DB_Authentication.dto.UserRegisterResponseDto;
import com.example.DB_Authentication.entity.Role;
import com.example.DB_Authentication.entity.User;
import com.example.DB_Authentication.respository.RoleRepository;
import com.example.DB_Authentication.respository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Set;

@Service
public class AuthService {
    private UserRepository userRepository;
    private PasswordEncoder passwordEncoder ;
    private RoleRepository roleRepository;
    public AuthService(UserRepository userRepository , RoleRepository roleRepository,PasswordEncoder passwordEncoder){
        this.userRepository=userRepository;
        this.roleRepository=roleRepository;
        this.passwordEncoder=passwordEncoder;
    }
    public UserRegisterResponseDto register(UserRegisterRequestDto userRegisterRequestDto){
        User user = new User();
        user.setUsername(userRegisterRequestDto.getUsername());
        String encodedPassword = passwordEncoder.encode(userRegisterRequestDto.getPassword());
        user.setPassword(encodedPassword);
        user.setEnabled(true);
        Role role = roleRepository.findByName("ROLE_USER").get();
        user.getRoles().add(role);
        userRepository.save(user);

        UserRegisterResponseDto userRegisterResponseDto = new UserRegisterResponseDto();
        userRegisterResponseDto.setUsername(user.getUsername());
        userRegisterResponseDto.setMessage("student saved");

        return userRegisterResponseDto;
    }

}
