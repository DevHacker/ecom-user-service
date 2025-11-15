package com.gtechsolutions.usermanagementservice.repository;

import com.gtechsolutions.usermanagementservice.entity.Address;
import org.springframework.data.mongodb.repository.MongoRepository;


public interface AddressRepository extends MongoRepository<Address, Long> {
}
