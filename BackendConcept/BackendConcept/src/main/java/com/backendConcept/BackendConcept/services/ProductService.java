package com.backendConcept.BackendConcept.services;

import org.springframework.data.domain.Pageable;

import com.backendConcept.BackendConcept.entities.PaginatedResponse;
import com.backendConcept.BackendConcept.entities.ScrollResponse;
import com.backendConcept.BackendConcept.entities.YtProductDto;

public interface ProductService {

    // pagination a/c to offset and limit
    // this method is not optimised
    PaginatedResponse<YtProductDto> getAll(
            String search,
            Boolean live,
            Boolean outOfStock,
            Double minPrice,
            Double maxPrice,
            Pageable pageable
    );

    // scroll-based pagination using ScrollPosition Api
    // this method is highly optimised
    ScrollResponse<YtProductDto> getAllWithScroll(
            String search,
            Boolean live,
            Boolean outOfStock,
            Double minPrice,
            Double maxPrice,
            String scrollId,
            int pageSize,
            String sortBy,
            String sortDirection
    );
}
