package com.dev.jwt.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.dev.jwt.dto.LoginDto;
import com.dev.jwt.dto.RegisterDto;
import com.dev.jwt.repo.UserRepository;
import com.dev.jwt.service.JwtService;
import com.dev.jwt.util.JwtUtil;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
@Slf4j
public class AuthController {

	private final UserRepository userRepository;

	private final PasswordEncoder encoder;
	
	private final JwtService service ;
	
	private final JwtUtil jwtUtil;

	@PostMapping("/register")
	public ResponseEntity<String> register(@RequestBody RegisterDto dto) {
		log.info("dto: {}", dto);
        return ResponseEntity.ok(service.register(dto));     		
	}

	@PostMapping("/login")
	public ResponseEntity<String> login(@RequestBody LoginDto dto) {
		return ResponseEntity.ok(service.login(dto));
	}
	
	@GetMapping("/api")
	public String protectedApi() {
		return "jwt successfully implemented";
	}

}
