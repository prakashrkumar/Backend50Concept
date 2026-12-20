package com.backendConcept.BackendConcept.services;

import org.springframework.data.domain.Pageable;

import com.backendConcept.BackendConcept.entities.PaginatedResponse;
import com.backendConcept.BackendConcept.entities.YtProductDto;

public interface ProductService {

    PaginatedResponse<YtProductDto> getAll(
            String search,
            Boolean live,
            Boolean outOfStock,
            Double minPrice,
            Double maxPrice,
            Pageable pageable
    );
}
