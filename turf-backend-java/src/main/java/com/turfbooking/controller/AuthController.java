
package com.turfbooking.controller;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import com.turfbooking.service.AuthService;
import com.turfbooking.entity.User;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

 private final AuthService service;

 @PostMapping("/register")
 public String register(@RequestBody User user){
  return service.register(user);
 }

 @PostMapping("/login")
 public String login(@RequestParam String email,@RequestParam String password){
  return service.login(email,password);
 }
}
