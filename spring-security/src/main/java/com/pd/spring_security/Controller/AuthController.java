package com.pd.spring_security.Controller;

import com.pd.spring_security.entity.AuthRequst;
import com.pd.spring_security.util.JWTUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AuthController {

    @Autowired
    AuthenticationManager authenticationManager;

    @Autowired
    JWTUtil jwtUtil;

    @PostMapping("/authenticate")
    public String generateToken(@RequestBody AuthRequst authRequst){
        try{
            System.out.println("user is going to authenticate");
        authenticationManager.authenticate(
          new UsernamePasswordAuthenticationToken(
                  authRequst.getUsername(),
                  authRequst.getPassword()
          )
        );
        System.out.println("user is authenticated");
        return jwtUtil.generateToken(authRequst.getUsername());
    }catch (Exception e){
        return "Invalid username or password";
        }
    }
}
