package com.example.todo.service;

import com.example.todo.model.UserModel;
import com.example.todo.repository.UserRepository;
import com.example.todo.util.jwtUtil;
import org.springframework.stereotype.Service;

@Service
public class AuthService {
    private  final UserRepository userRepository;
    private final jwtUtil jwtUtil;
    public AuthService(UserRepository userRepository, jwtUtil jwtUtil){
        this.userRepository=userRepository;
        this.jwtUtil = jwtUtil;
    }
    public String register(String username,String password){
        UserModel user=new UserModel();
        user.setUsername(username);
        user.setPassword(password);
        userRepository.save(user);
        return "Welcome yeahhhh 🔥🔥";
    }
    public String login(String username,String password){
        UserModel user=userRepository.findByUsername(username)
                .orElseThrow(()->new RuntimeException("Aatankwaadi"));
        if(!password.matches(user.getPassword())){
            throw new RuntimeException("Invalid Password");
        }
        return jwtUtil.generateToken(username);
    }

}
