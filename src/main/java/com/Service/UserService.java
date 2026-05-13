package com.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import com.DTO.LoginDTO;
import com.Entity.UserEntity;
import com.Repository.UserRepository;

import jakarta.validation.Valid;

@Service
public class UserService {
	@Autowired
	UserRepository userRepository;
	
	public List<UserEntity> getalUsers() {
		return userRepository.findAll();
	}
	
	public void deleteUser(UUID id) {
		if(userRepository.existsById(id)) {
			userRepository.deleteById(id);
		}
		else {
			throw new RuntimeException("Id is Wrong");
		}
		
	}
	public void updateUser(UUID id,UserEntity updateuser) {
		if(userRepository.existsById(id)) {
			updateuser.setUserID(id);
			userRepository.save(updateuser);
		}
		else {
			throw new RuntimeException("Id is Wrong");
		}
	}
}
