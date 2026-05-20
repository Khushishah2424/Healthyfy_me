package com.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Entity.UserHealthinfoEntity;
import com.Repository.UserHealthinfoRepository;

@Service
public class HealthInfoService {
	@Autowired
	UserHealthinfoRepository userHealthinfoRepository;
	public void adduserhealthinfo(UserHealthinfoEntity userHealthinfoEntity) {
		userHealthinfoRepository.save(userHealthinfoEntity);
	}
	
	public List<UserHealthinfoEntity> gethealthinfo() {
		return userHealthinfoRepository.findAll();
	}
	
	
	
}
