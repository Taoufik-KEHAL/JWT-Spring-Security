package com.taoufik.jwtsdia.controller;

import com.taoufik.jwtsdia.dto.AuthResponse;
import com.taoufik.jwtsdia.dto.LoginRequest;
import com.taoufik.jwtsdia.dto.RegisterRequest;
import com.taoufik.jwtsdia.entity.AppUser;
import com.taoufik.jwtsdia.repository.UserRepository;
import com.taoufik.jwtsdia.service.CustomerUserDetailService;
import com.taoufik.jwtsdia.security.JwtService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author
 **/

@RestController
@RequestMapping("/auth")
public class AuthController {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;
    private final CustomerUserDetailService  userDetailService;

    public AuthController(UserRepository userRepository, PasswordEncoder passwordEncoder, AuthenticationManager authenticationManager, JwtService jwtService, CustomerUserDetailService customerUserDetailService) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
        this.userDetailService = customerUserDetailService;
    }
    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody RegisterRequest registerRequest) {
    if (userRepository.existsByEmail(registerRequest.email())) {
        return ResponseEntity.badRequest().body("Email already exists");
    }
    AppUser appUser = new AppUser();
    appUser.setEmail(registerRequest.email());
    appUser.setPassword(passwordEncoder.encode(registerRequest.password()));
    appUser.setRole("ADMIN");
    userRepository.save(appUser);

    return ResponseEntity.ok().body("User registered successfully");
    }

    @PostMapping("/login")
    public AuthResponse login(@RequestBody LoginRequest loginRequest) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        loginRequest.email(),
                        loginRequest.password()
                )
        );
    UserDetails user = userDetailService.loadUserByUsername(loginRequest.email());
    String jwt = jwtService.generateToken(user);
    return new AuthResponse(jwt);

    }
}