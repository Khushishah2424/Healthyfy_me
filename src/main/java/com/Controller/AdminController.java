package com.Controller;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.Entity.IngredientEntity;
import com.Repository.IngredientRepository;
import com.Service.IngredientService;

import jakarta.validation.Valid;

@RestController
public class AdminController {
	@Autowired
	IngredientService ingredientService;
	
	@Autowired
	IngredientRepository ingredientRepository;
	@PostMapping("/addIngredient")
	public ResponseEntity<?> addIngredients(@Valid @RequestBody IngredientEntity ingredients) {
		ingredientService.addIngredient(ingredients);
		return ResponseEntity.status(HttpStatus.OK).body(ingredients);
		
		
		
	}
	
	@GetMapping("/getIngredients")
	public List<IngredientEntity> getall(){
		return ingredientService.getalIngredient();
		
	}
	
	@DeleteMapping("/deleteIngredient/{id}")
	public ResponseEntity<?> deleteIngredient(@PathVariable UUID id){
		ingredientService.deleteIngredient(id);
		return ResponseEntity.status(HttpStatus.OK).build();
		
	}
	@PutMapping("/updateIngredient/{id}")
	public ResponseEntity<?> updateIngredient(@PathVariable UUID id,@RequestBody IngredientEntity update){
		if(!ingredientRepository.existsById(id)) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("ingredients not found");
		}
		update.setIngredientId(id);
		ingredientRepository.save(update);
		
		return ResponseEntity.ok("updated");
	}
}
