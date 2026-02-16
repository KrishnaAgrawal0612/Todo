package com.example.todo.controller;

import com.example.todo.dto.LoginRequestdto;
import com.example.todo.service.AuthService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {
    private final AuthService authService;

    public AuthController(AuthService authService){
        this.authService=authService;
    }
    @PostMapping("/register")
    public String register(@RequestBody LoginRequestdto request){
        return authService.register(
                request.getUsername(),
                request.getPassword()
        );
    }
    @PostMapping("/login")
    public String login(@RequestBody LoginRequestdto request){
        return authService.login(
                request.getUsername(),
                request.getPassword()
        );
    }
}
