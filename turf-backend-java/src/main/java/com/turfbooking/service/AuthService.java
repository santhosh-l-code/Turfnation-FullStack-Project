
package com.turfbooking.service;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.turfbooking.repository.UserRepository;
import com.turfbooking.entity.User;
import com.turfbooking.security.JwtUtil;
import org.springframework.security.crypto.password.PasswordEncoder;

@Service @RequiredArgsConstructor
public class AuthService {

 private final UserRepository repo;
 private final JwtUtil jwt;
 private final PasswordEncoder encoder;

 public String register(User user){
  user.setPassword(encoder.encode(user.getPassword()));
  repo.save(user);
  return "Registered Successfully";
 }

 public String login(String email, String password){
  User user = repo.findByEmail(email);
  if(user!=null && encoder.matches(password,user.getPassword())){
   return jwt.generateToken(email,user.getRole());
  }
  return "Invalid Credentials";
 }
}
