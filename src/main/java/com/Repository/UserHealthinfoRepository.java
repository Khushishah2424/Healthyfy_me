package com.Repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.Entity.UserHealthinfoEntity;

@Repository
public interface UserHealthinfoRepository extends JpaRepository<UserHealthinfoEntity, UUID>{

}
