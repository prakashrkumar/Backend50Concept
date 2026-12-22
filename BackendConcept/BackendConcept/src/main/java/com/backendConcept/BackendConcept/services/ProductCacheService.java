package com.backendConcept.BackendConcept.services;

import com.backendConcept.BackendConcept.entities.ScrollResponse;
import com.backendConcept.BackendConcept.entities.YtProductDto;

public interface ProductCacheService {

    public void cacheScrollReponse(
            ScrollResponse<YtProductDto> response,
            String search,
            Boolean live,
            Boolean outOfStock,
            Double minPrice,
            Double maxPrice,
            String scrollId,
            Integer pageSize,
            String sortBy,
            String sortDirection
    );

    public ScrollResponse<YtProductDto> getCacheScrollResponse(
            String search,
            Boolean live,
            Boolean outOfStock,
            Double minPrice,
            Double maxPrice,
            String scrollId,
            Integer pageSize,
            String sortBy,
            String sortDirection
    );

    public void evictAllScrollCache();
}
