package org.example.controller;

import org.example.dto.LoginRequestDto;
import org.example.dto.LoginResponseDto;
import org.example.service.JWTService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ResourceLoader;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {


    @Autowired
    private ResourceLoader resourceLoader;

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JWTService jwtService;





    @PostMapping("/login")
    public LoginResponseDto login(@RequestBody LoginRequestDto loginRequestDto){

        Authentication requestAuthentication = UsernamePasswordAuthenticationToken.unauthenticated(
                loginRequestDto.getUserName(),loginRequestDto.getPassword()
        );

        Authentication authentication = authenticationManager.authenticate(requestAuthentication);
        String token = jwtService.generateToken(authentication);

        return new LoginResponseDto(token);
    }
}
