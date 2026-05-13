package com.Controller;

import java.time.LocalDate;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.DTO.LoginDTO;
import com.Entity.UserEntity;
import com.Repository.UserRepository;
import com.Service.SessionService;
import com.Service.UserService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@Tag(name = "User APIs", description = "Operations related to Users")
@RestController
public class SessionController {
	
	
	@Autowired
	SessionService sessionService;
	BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

	@Operation(summary = "User Registration")
	@PostMapping("/signup")
	public ResponseEntity<?> signup(@Valid @RequestBody UserEntity user){
		try {
			sessionService.signup(user);
		}
		catch(RuntimeException e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
		}
		
		return ResponseEntity.status(HttpStatus.OK).body(user);
	}
	
	@PostMapping("/login")
	public ResponseEntity<?> login(@RequestBody LoginDTO user){
		try {
			sessionService.login(user);
		}
		catch(RuntimeException e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
		}
		
		return ResponseEntity.status(HttpStatus.OK).body(user);
		
	}
	
	
}
