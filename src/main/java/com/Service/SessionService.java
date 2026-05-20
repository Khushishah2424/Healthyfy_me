package com.Service;

import java.time.LocalDate;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.DTO.LoginDTO;
import com.Entity.UserEntity;
import com.Repository.UserRepository;

@Service
public class SessionService {
	@Autowired
	UserRepository userRepository;
	BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
	public UserEntity  signup(  UserEntity user){
		
		Optional<UserEntity>  op = userRepository.findByEmail(user.getEmail());
		if(op.isPresent()) {
			throw new RuntimeException("email alresdy exixts");
		}
			user.setRole("user");
			String EncodedPasword = passwordEncoder.encode(user.getPassword());
			user.setPassword(EncodedPasword);
			
			user.setCreatedAt(LocalDate.now().toString());
			userRepository.save(user);
			return user;

	}
	public UserEntity login(LoginDTO user) {
		Optional<UserEntity> op = userRepository.findByEmail(user.getEmail());
		if(op.isPresent()) {
			UserEntity Dbuser = op.get();
			if(passwordEncoder.matches(user.getPassword(), Dbuser.getPassword())) {
				return Dbuser;
			}
		}
		throw new RuntimeException("wrong");
		
	}
	
}
