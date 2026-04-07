package com.microservices.product_service.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.microservices.product_service.DTO.ProductRequest;
import com.microservices.product_service.Repository.ProductRepository;
import com.microservices.product_service.model.Product;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class ProductService{

    @Autowired
    private ProductRepository productRepository;

    public void creatProduct(ProductRequest productRequest){
        Product product = Product.builder()
        .name(productRequest.getName())
        .description(productRequest.getDescription())
        .price(productRequest.getPrice())
        .build();

        productRepository.save(product);
        log.info("product {} is saved ", product.getId());
    }

    
}