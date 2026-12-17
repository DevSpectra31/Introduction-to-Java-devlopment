package com.example.DB_Authentication.service;

import com.example.DB_Authentication.dto.UserRegisterRequestDto;
import com.example.DB_Authentication.dto.UserRegisterResponseDto;
import com.example.DB_Authentication.entity.User;
import com.example.DB_Authentication.respository.UserRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {
    private UserRepository userRepository;
    private PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
    public AuthService(UserRepository userRepository){
        this.userRepository=userRepository;
    }
    public UserRegisterResponseDto register(UserRegisterRequestDto userRegisterRequestDto){
        User user = new User();
        user.setUsername(userRegisterRequestDto.getUsername());
        String encodedPassword = passwordEncoder.encode(userRegisterRequestDto.getPassword());
        user.setPassword(encodedPassword);
        user.setEnabled(true);
        userRepository.save(user);

        UserRegisterResponseDto userRegisterResponseDto = new UserRegisterResponseDto();
        userRegisterResponseDto.setUsername(user.getUsername());
        userRegisterResponseDto.setMessage("student saved");

        return userRegisterResponseDto;
    }
}
