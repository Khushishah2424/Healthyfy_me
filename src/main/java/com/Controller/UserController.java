package com.Controller;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.Entity.UserEntity;
import com.Service.UserService;


@RestController
public class UserController {
	@Autowired
	UserService userService;
	@GetMapping("/getallUsers")
	public List<UserEntity> getallUsers(){
		
			return userService.getalUsers();
	}
	
	@DeleteMapping("/deleteUser/{id}")
	public ResponseEntity<?> deleteUser(@PathVariable UUID id){
		try {
			userService.deleteUser(id);
			return ResponseEntity.ok("USer deleted Succesfuly");
		}
		catch(RuntimeException e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
		}
		
	}
	@PutMapping("/updateUser/{id}")
	public ResponseEntity<?> updateUser(@PathVariable UUID id,@RequestBody UserEntity updateUSer){
		try {
			userService.updateUser(id, updateUSer);
			return ResponseEntity.status(HttpStatus.OK).body(updateUSer);
		}
		catch(RuntimeException e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
		}
	}
}
