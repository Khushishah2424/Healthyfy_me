package com.Entity;

import java.time.LocalDate;
import java.util.UUID;

import jakarta.annotation.Generated;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

@Entity
@Table(name = "users")
public class UserEntity {
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	UUID userID;
	@NotBlank(message = "ENter firstNAme")
	String firstName;
	@NotBlank
	String lastName;
	@NotBlank
	String gender;
	@NotNull
	int age;
	@NotBlank(message = "ENter email")
	@Email
	String email;
	@NotBlank
	String password;

	String role;
	LocalDate createdAt;
	Boolean lockAcc;
	int invalidAttemptCount;
	public UUID getUserID() {
		return userID;
	}
	public void setUserID(UUID userID) {
		this.userID = userID;
	}
	public String getFirstName() {
		return firstName;
	}
	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}
	public String getLastName() {
		return lastName;
	}
	public void setLastName(String lastName) {
		this.lastName = lastName;
	}
	public String getGender() {
		return gender;
	}
	public void setGender(String gender) {
		this.gender = gender;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public String getRole() {
		return role;
	}
	public void setRole(String role) {
		this.role = role;
	}
	public LocalDate getCreatedAt() {
		return createdAt;
	}
	public void setCreatedAt(LocalDate createdAt) {
		this.createdAt = createdAt;
	}
	
	public Boolean getLockAcc() {
		return lockAcc;
	}
	public void setLockAcc(Boolean lockAcc) {
		this.lockAcc = lockAcc;
	}
	public int getInvalidAttemptCount() {
		return invalidAttemptCount;
	}
	public void setInvalidAttemptCount(int invalidAttemptCount) {
		this.invalidAttemptCount = invalidAttemptCount;
	}
	
	
	
}
