package com.microservices.product_service.Repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import com.microservices.product_service.model.Product;

public interface ProductRepository extends MongoRepository<Product,String>{

}