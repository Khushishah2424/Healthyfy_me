package com.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Entity.IngredientEntity;
import com.Repository.IngredientRepository;

@Service
public class IngredientService {
	@Autowired
	IngredientRepository ingredientRepository;
	public void addIngredient(IngredientEntity ingredient) {
		String name = ingredient.getName().trim().toLowerCase();
		Optional<IngredientEntity> op = ingredientRepository.findByNameIgnoreCase(ingredient.getName());
		if(op.isPresent()) {
			throw new RuntimeException("alreasy Exists");
		}
		ingredient.setName(name);
		ingredient.setCreatedAt(LocalDate.now());
		ingredientRepository.save(ingredient);
		
	}
	public List<IngredientEntity> getalIngredient(){
		return ingredientRepository.findAll();
	}
	
	public void deleteIngredient(UUID id) {
		if(!ingredientRepository.existsById(id)) {
			throw new RuntimeException("id not found");
		}
		ingredientRepository.deleteById(id);
		
	}
	
}
