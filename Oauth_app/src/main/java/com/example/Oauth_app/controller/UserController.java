package com.example.Oauth_app.controller;

import com.example.Oauth_app.entity.User;
import com.example.Oauth_app.service.UserService;
import jakarta.persistence.GeneratedValue;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.core.oidc.user.OidcUser;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.security.Provider;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserService userService;

    @GetMapping("/")
    public String Home(){
        return """
                Public Home 
                Login using : http://localhost:8080/oauth2/authorization/google
                """;
    }
    @GetMapping("/profile")
    public Map<String,Object> profile(@AuthenticationPrincipal OidcUser oidcUser){

        User user = userService.findByproviderAndSubject("google",oidcUser.getSubject()).orElseThrow();

        Map<String,Object> response = new HashMap<>();
        response.put(
                "internalUserId",
                user.getId()
        );

        response.put(
                "provider",
                user.getProvider()
        );

        response.put(
                "subject",
                oidcUser.getSubject()
        );

        response.put(
                "name",
                oidcUser.getClaimAsString("name")
        );

        response.put(
                "email",
                oidcUser.getClaimAsString("email")
        );

        return response;
    }
}
