package com.nutritionshop.nutritionshops.repository;

import java.util.Optional;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.nutritionshop.nutritionshops.Models.User;

public interface UserRepository extends MongoRepository<User,String >{
    Optional<User> findByEmail(String email);

}
