package com.market.auth.service;

import com.market.auth.model.UserCredential;
import com.market.auth.repository.UserCredentialRepository;
import com.market.auth.security.JwtUtil;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final UserCredentialRepository repository;
    private final BCryptPasswordEncoder encoder;
    private final JwtUtil jwtUtil;

    public AuthService(UserCredentialRepository repository,
                       BCryptPasswordEncoder encoder,
                       JwtUtil jwtUtil) {
        this.repository = repository;
        this.encoder = encoder;
        this.jwtUtil = jwtUtil;
    }

    public String register(String username, String password){
        var encodedPassword=encoder.encode(password);
        var userCredential=new UserCredential();
        userCredential.setUsername(username);
        userCredential.setPassword(encodedPassword);
        repository.save(userCredential);
        return jwtUtil.generateToken(username);
    }

    public String login(String username, String password){
        UserCredential user=repository.findByUsername(username).
                orElseThrow(()-> new RuntimeException("Invalid credential"));
        if(!encoder.matches(password,user.getPassword())){
            throw new RuntimeException("Invalid credential");
        }
        return jwtUtil.generateToken(username);
    }
}
