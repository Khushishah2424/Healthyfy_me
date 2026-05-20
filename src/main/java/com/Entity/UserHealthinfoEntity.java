package com.Entity;

import java.util.UUID;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name = "userHealth")
public class UserHealthinfoEntity {
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	UUID UserHealthinfo;
//	fk -> useriD
	@NotNull
	int height;
	@NotNull
	int weight;
	String profilePicURL;
	public UUID getUserHealthinfo() {
		return UserHealthinfo;
	}
	public void setUserHealthinfo(UUID userHealthinfo) {
		UserHealthinfo = userHealthinfo;
	}
	public int getHeight() {
		return height;
	}
	public void setHeight(int height) {
		this.height = height;
	}                                                                                                 
	public int getWeight() {
		return weight;
	}
	public void setWeight(int weight) {
		this.weight = weight;
	}
	public String getProfilePicURL() {
		return profilePicURL;
	}
	public void setProfilePicURL(String profilePicURL) {
		this.profilePicURL = profilePicURL;
	}
	
	
	
}
