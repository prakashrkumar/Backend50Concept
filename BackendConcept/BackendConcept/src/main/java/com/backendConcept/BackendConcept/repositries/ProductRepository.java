package com.backendConcept.BackendConcept.repositries;

import java.util.List;
import java.util.Optional;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import com.backendConcept.BackendConcept.entities.Product;

public interface ProductRepository extends JpaRepository<Product,Long>,JpaSpecificationExecutor<Product> {
    // custom method/1.query method
    // implementation of these method are automatically done by framework

    List<Product>findByTitleIgnoreCase(String title);

    List<Product>findByLive(boolean live);

    List<Product>findByOutOfStock(boolean outOfStock);

    Optional<Product> findByProductIdAndTitle(long productId, String title);

    boolean existsByTitle(String title);


    //2. query method


    
}
