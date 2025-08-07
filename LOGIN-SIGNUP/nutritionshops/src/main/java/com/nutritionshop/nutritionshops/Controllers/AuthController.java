package com.nutritionshop.nutritionshops.Controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.RequestEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.nutritionshop.nutritionshops.Models.LoginUser;
import com.nutritionshop.nutritionshops.Models.User;
import com.nutritionshop.nutritionshops.Services.AuthService;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private AuthService Authservice;

    @PostMapping("/login")
    public ResponseEntity<?> Login(@RequestBody LoginUser tempuser){
        User user=Authservice.Login(tempuser.email, tempuser.password);
        if(user==null){
            return ResponseEntity.badRequest().body("Invalid email or password");
        }
        return ResponseEntity.ok().body(user);

    }
    @PostMapping("/register")
    public ResponseEntity<?> Register(@RequestBody User tempuser){
        User newUser=Authservice.Register(tempuser);
        if(newUser==null){
            return ResponseEntity.badRequest().body("User already exists");
        }
        return ResponseEntity.ok().body(newUser);
    }

    @GetMapping("/hello")
    public ResponseEntity<?> Hello(){
        return ResponseEntity.ok().body("Hello from Nutrition Shop");
    }

}
