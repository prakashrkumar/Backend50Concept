package com.backendConcept.BackendConcept.services;

import org.springframework.data.jpa.domain.Specification;

import com.backendConcept.BackendConcept.entities.Product;

public interface SpecificationService {

    Specification<Product> search(
            String search,
            Boolean live,
            Boolean outOfStock,
            Double minPrice,
            Double maxPrice
    );
}
