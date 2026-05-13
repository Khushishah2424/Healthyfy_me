package com.Repository;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.Entity.IngredientEntity;

@Repository
public interface IngredientRepository extends JpaRepository<IngredientEntity, UUID> {
	Optional<IngredientEntity> findByNameIgnoreCase(String name);
	
}
