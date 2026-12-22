package com.backendConcept.BackendConcept.impl;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.ScrollPosition;
import org.springframework.data.domain.Sort;
import org.springframework.data.domain.Window;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import com.backendConcept.BackendConcept.config.ScrollPositionCode;
import com.backendConcept.BackendConcept.entities.PaginatedResponse;
import com.backendConcept.BackendConcept.entities.Product;
import com.backendConcept.BackendConcept.entities.ScrollResponse;
import com.backendConcept.BackendConcept.entities.YtProductDto;
import com.backendConcept.BackendConcept.repositries.ProductRepository;
import com.backendConcept.BackendConcept.services.ProductCacheService;
import com.backendConcept.BackendConcept.services.ProductService;
import com.backendConcept.BackendConcept.services.SpecificationService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;
    private final ModelMapper modelMapper;
    private final SpecificationService specificationService;
    private final ProductCacheService productCacheService;

    private Logger log = LoggerFactory.getLogger(ProductServiceImpl.class);

    @Override
    public PaginatedResponse<YtProductDto> getAll(String search, Boolean live, Boolean outOfStock, Double minPrice,
            Double maxPrice, Pageable pageable) {
        Page<Product> pageProduct = productRepository.findAll(
                specificationService.search(search, live, outOfStock, minPrice, maxPrice),
                pageable);
        List<YtProductDto> ytProductDtoList = pageProduct.getContent().stream()
                .map(product -> modelMapper.map(product, YtProductDto.class)).toList();
        PaginatedResponse<YtProductDto> paginatedResponse = PaginatedResponse.<YtProductDto>builder()
                .totalElements(pageProduct.getTotalElements())
                .currentPage(pageProduct.getNumber())
                .isFirstPage(pageProduct.isFirst())
                .isLastPage(pageProduct.isLast())
                .pageSize(pageProduct.getSize())
                .totalPages(pageProduct.getTotalPages())
                .items(ytProductDtoList)
                .build();

        return paginatedResponse;
    }

    // scroll-based pagination scrollPosition Api
    @Override
    public ScrollResponse<YtProductDto> getAllWithScroll(String search, Boolean live, Boolean outOfStock,
            Double minPrice, Double maxPrice, String scrollId, int pageSize, String sortBy, String sortDirection) {

        log.debug("Cachecking cache for search={},live={},outOfSock={}", search, live, outOfStock);
        ScrollResponse<YtProductDto> cachedScrollResponse = productCacheService.getCacheScrollResponse(search, live,
                outOfStock, minPrice, maxPrice, scrollId, pageSize, sortBy, sortDirection);
        if (cachedScrollResponse != null) {
            log.debug("Cachecking cache for search={},live={},outOfSock={}", search, live, outOfStock);
            return cachedScrollResponse;
        }
        log.debug("Cache miss,quering databaser");

        // Decode scroll position
        ScrollPosition position = ScrollPositionCode.decode(scrollId);

        // Build Filter specification
        Specification<Product> spec = specificationService.search(search, live, outOfStock, minPrice, maxPrice);

        // Build Dynamic sort
        Sort.Direction direction = sortDirection.equalsIgnoreCase("ASC")
                ? Sort.Direction.ASC
                : Sort.Direction.DESC;

        // Validate and map sortBy field
        String validatedSortBy = validateAndMapSortField(sortBy);

        Sort sort;
        if (validatedSortBy.equals("productId")) {
            sort = Sort.by(direction, "productId");
        } else {
            // Multi-Field sort field + productId for stable sorting
            sort = Sort.by(direction, validatedSortBy)
                    .and(Sort.by(direction, "productId"));
        }

        // if cache hit
        // fetch products using window API with fluent query
        // statement is for actual db call
        Window<Product> window = productRepository.findBy(spec, query -> query.limit(pageSize)
                .sortBy(sort)
                .scroll(position));

        // convert to dtos
        List<YtProductDto> ytProductDtosList = window.getContent().stream()
                .map(product -> modelMapper.map(product, YtProductDto.class)).toList();

        // Get next scroll position (only if there are items and more pages exist)
        String nextScrollId = null;
        if (!window.isEmpty() && window.hasNext()) {
            ScrollPosition nextPosition = window.positionAt(window.size() - 1);
            nextScrollId = ScrollPositionCode.encode(nextPosition);
        }

        ScrollResponse<YtProductDto> responseToReturn = ScrollResponse.<YtProductDto>builder()
                .items(ytProductDtosList)
                .scrollId(nextScrollId)
                .hasNext(window.hasNext())
                .pageSize(pageSize)
                .build();

        log.debug("caching scroll response for future requests ");

        // ye cache me data store karta
        productCacheService.cacheScrollReponse(responseToReturn, search, live, outOfStock, minPrice, maxPrice,
                nextScrollId, pageSize, validatedSortBy, sortDirection);

        // Build response
        return responseToReturn;
    }

    public String validateAndMapSortField(String sortBy) {
        return switch (sortBy.toLowerCase()) {
            case "productid", "id" -> "productId";
            case "title", "name" -> "title";
            case "price" -> "price";
            case "createat", "create", "createdat" -> "createdAt";
            case "updateat", "updated", "updatedat" -> "updatedAt";
            case "live", "status" -> "live";
            case "outofstock", "stock" -> "outOfStock";
            default -> "productId"; // default
        };
    }
}
