package com.Controller;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.Entity.UserHealthinfoEntity;
import com.Service.HealthInfoService;

import jakarta.validation.Valid;

@Controller
public class HealthinfoController {
	@Autowired
	HealthInfoService healthInfoService;
	@PostMapping("/addhealthinfo")
	public ResponseEntity<?> adduserhealthinfo(@Valid @RequestBody UserHealthinfoEntity userHealthinfoEntity ){
		healthInfoService.adduserhealthinfo(userHealthinfoEntity);
		return ResponseEntity.status(HttpStatus.OK).body(userHealthinfoEntity);
		
	}
	@GetMapping("/gethealthinfo")
	public List<UserHealthinfoEntity> getall(){
		return healthInfoService.gethealthinfo();
	}
	
}
