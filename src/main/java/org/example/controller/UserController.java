package org.example.controller;

import org.example.dto.UserRegisterRequestDto;
import org.example.dto.UserRegisterResponseDto;
import org.example.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private AuthService authService;


    @PostMapping("/register")
    public ResponseEntity<UserRegisterResponseDto> register(@RequestBody UserRegisterRequestDto userRegisterRequestDto){

        UserRegisterResponseDto userRegisterResponseDto = authService.register(userRegisterRequestDto);
        return ResponseEntity.ok(userRegisterResponseDto);
    }

//    @GetMapping("/csrf")
//    public CsrfToken getcsrf(CsrfToken csrfToken){
//        return csrfToken;
//    }

    @GetMapping("/hello")
    public String hello(){
        return "hi kuldeep";
    }









}
