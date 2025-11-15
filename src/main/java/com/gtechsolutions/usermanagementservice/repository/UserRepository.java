package com.gtechsolutions.usermanagementservice.repository;

import com.gtechsolutions.usermanagementservice.entity.User;
import org.springframework.data.mongodb.repository.MongoRepository;


public interface UserRepository extends MongoRepository<User, String> {
}
