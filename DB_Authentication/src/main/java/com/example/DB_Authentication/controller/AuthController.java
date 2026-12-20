package com.example.DB_Authentication.controller;

import com.example.DB_Authentication.dto.LoginRequestDto;
import com.example.DB_Authentication.dto.LoginResponseDto;
import com.example.DB_Authentication.service.JWTService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.config.annotation.rsocket.RSocketSecurity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth/api")
public class AuthController {

    @Autowired
    private AuthenticationManager authenicationManager;

    @Autowired
    private JWTService jwtService;
    public AuthController(JWTService jwtService
    ){
        this.jwtService=jwtService;
    }
    @PostMapping("/login")
    public ResponseEntity<LoginResponseDto> loginUser(@RequestBody LoginRequestDto loginRequestDto){
        Authentication authenticationrequest = UsernamePasswordAuthenticationToken.unauthenticated(
                loginRequestDto.getUsername(),
                loginRequestDto.getPassword()
        );
        Authentication authentication = authenicationManager.authenticate(authenticationrequest);

        String token = jwtService.GenerateToken(authentication);
        LoginResponseDto loginResponseDto  = new LoginResponseDto(token);

        return ResponseEntity.ok(loginResponseDto);
    }

}
