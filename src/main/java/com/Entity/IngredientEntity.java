package com.Entity;

import java.time.LocalDate;
import java.util.UUID;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name = "ingredient")
public class IngredientEntity {
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	UUID ingredientId;
	
	@NotBlank
	String name;
	@NotBlank
	String description;
	@NotBlank
	String healthRating;
	@NotNull
	private Boolean isHealthy;
	@NotNull
	private Boolean isJunk;
	@NotNull
	private Boolean isNatural;
	@NotNull
	private Boolean isVegan;
	@NotNull
	private Boolean isGlutenFree;
	@NotNull
	private Boolean isDiaryFree;

	private Boolean highsugar;
	private Boolean highFat;
	private Boolean highSalt;
	private String recommandation;
	String createdBy;
	LocalDate createdAt;
	Boolean kidAllow;
	Boolean pregnentLadyAllow;
	Boolean elderAllow;
	public UUID getIngredientId() {
		return ingredientId;
	}
	public void setIngredientId(UUID ingredientId) {
		this.ingredientId = ingredientId;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public String getHealthRating() {
		return healthRating;
	}
	public void setHealthRating(String healthRating) {
		this.healthRating = healthRating;
	}
	public Boolean getIsHealthy() {
		return isHealthy;
	}
	public void setIsHealthy(Boolean isHealthy) {
		this.isHealthy = isHealthy;
	}
	public Boolean getIsJunk() {
		return isJunk;
	}
	public void setIsJunk(Boolean isJunk) {
		this.isJunk = isJunk;
	}
	public Boolean getIsNatural() {
		return isNatural;
	}
	public void setIsNatural(Boolean isNatural) {
		this.isNatural = isNatural;
	}
	public Boolean getIsVegan() {
		return isVegan;
	}
	public void setIsVegan(Boolean isVegan) {
		this.isVegan = isVegan;
	}
	public Boolean getIsGlutenFree() {
		return isGlutenFree;
	}
	public void setIsGlutenFree(Boolean isGlutenFree) {
		this.isGlutenFree = isGlutenFree;
	}
	public Boolean getIsDiaryFree() {
		return isDiaryFree;
	}
	public void setIsDiaryFree(Boolean isDiaryFree) {
		this.isDiaryFree = isDiaryFree;
	}
	public Boolean getHighsugar() {
		return highsugar;
	}
	public void setHighsugar(Boolean highsugar) {
		this.highsugar = highsugar;
	}
	public Boolean getHighFat() {
		return highFat;
	}
	public void setHighFat(Boolean highFat) {
		this.highFat = highFat;
	}
	public Boolean getHighSalt() {
		return highSalt;
	}
	public void setHighSalt(Boolean highSalt) {
		this.highSalt = highSalt;
	}
	public String getRecommandation() {
		return recommandation;
	}
	public void setRecommandation(String recommandation) {
		this.recommandation = recommandation;
	}
	public String getCreatedBy() {
		return createdBy;
	}
	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}
	public LocalDate getCreatedAt() {
		return createdAt;
	}
	public void setCreatedAt(LocalDate createdAt) {
		this.createdAt = createdAt;
	}
	public Boolean getKidAllow() {
		return kidAllow;
	}
	public void setKidAllow(Boolean kidAllow) {
		this.kidAllow = kidAllow;
	}
	public Boolean getPregnentLadyAllow() {
		return pregnentLadyAllow;
	}
	public void setPregnentLadyAllow(Boolean pregnentLadyAllow) {
		this.pregnentLadyAllow = pregnentLadyAllow;
	}
	public Boolean getElderAllow() {
		return elderAllow;
	}
	public void setElderAllow(Boolean elderAllow) {
		this.elderAllow = elderAllow;
	}
	
}
