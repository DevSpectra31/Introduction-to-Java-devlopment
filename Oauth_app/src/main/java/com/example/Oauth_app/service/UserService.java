package com.example.Oauth_app.service;

import com.example.Oauth_app.entity.User;
import com.example.Oauth_app.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.oauth2.core.oidc.user.OidcUser;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {
    @Autowired
    private UserRepository userRepository;

    public User registerOrUpdate(String Provider, OidcUser oidcUser){

        String providerSubject = oidcUser.getSubject();
        String name = oidcUser.getClaimAsString("name");
        String email = oidcUser.getClaimAsString("email");

        Optional<User> existinguser = userRepository.findByProviderAndProviderSubject(Provider,providerSubject);

        if (existinguser.isPresent()){
            User user = existinguser.get();
            user.setName(name);
            user.setEmail(email);
            return user;
        }
        User newuser = new User(name,email,Provider,providerSubject);
        return userRepository.save(newuser);
    }
    public Optional<User> findByproviderAndSubject(String provider,String subject){
        return userRepository.findByProviderAndProviderSubject(provider,subject);
    }
}
