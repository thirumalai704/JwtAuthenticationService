package com.dev.jwt.service;


import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;

import com.dev.jwt.dto.LoginDto;
import com.dev.jwt.dto.RegisterDto;
import com.dev.jwt.entity.UserEntity;
import com.dev.jwt.repo.UserRepository;
import com.dev.jwt.util.JwtUtil;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
public class JwtService {
	
	private final UserRepository repository;
	
	private final PasswordEncoder encoder;
	
	private final JwtUtil jwtUtil;
	
	private final AuthenticationManager authenticationManager;
	 
	public String register(RegisterDto dto) {
		
		UserEntity user = new UserEntity();
		System.out.println(user.getEmail());
		user.setName(dto.getName());
		user.setEmail(dto.getEmail());
		user.setPassword(encoder.encode(dto.getPassword()));
		repository.save(user);
		String token = jwtUtil.generateToken(user.getEmail());
		log.info("got token token{}",token);
		return token;
	}
	
	public String login(LoginDto dto) {
		 authenticationManager.authenticate(
	                new UsernamePasswordAuthenticationToken(
	                		dto.getEmail(),
	                		dto.getPassword()));
		 
		 String token = jwtUtil.generateToken(dto.getEmail());

		return token;
	}
	


}
