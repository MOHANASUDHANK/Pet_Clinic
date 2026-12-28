package com.example.petclinic.repository;

import com.example.petclinic.model.User;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface UserRepository extends MongoRepository<User,String> {

}
