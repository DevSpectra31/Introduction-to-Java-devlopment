package com.example.DB_Authentication.controller;

import com.example.DB_Authentication.dto.UserRegisterRequestDto;
import com.example.DB_Authentication.dto.UserRegisterResponseDto;
import com.example.DB_Authentication.service.AuthService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class UserController {
    private AuthService authService;
    public UserController(AuthService  authService){
        this.authService=authService;
    }
    @GetMapping("/hello")
    public String sayHello(Authentication authentication){
        return "Hello, you are authenticated as :" + authentication.getName();
    }

    @PostMapping("/register")
    public ResponseEntity<UserRegisterResponseDto> register(@RequestBody UserRegisterRequestDto userRegisterRequestDto){
        System.out.println("register controller called");
        UserRegisterResponseDto userRegisterResponseDto = authService.register(userRegisterRequestDto);

        return ResponseEntity.ok(userRegisterResponseDto);
    }

    @GetMapping("/token")
    public CsrfToken getToken(CsrfToken csrfToken){

        System.out.println("token endpoint called");
        return csrfToken;
    }
}
