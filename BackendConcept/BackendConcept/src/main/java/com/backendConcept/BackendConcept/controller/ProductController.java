package com.backendConcept.BackendConcept.controller;

import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.backendConcept.BackendConcept.entities.PaginatedResponse;
import com.backendConcept.BackendConcept.entities.ScrollResponse;
import com.backendConcept.BackendConcept.entities.YtProductDto;
import com.backendConcept.BackendConcept.services.ProductService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("api/v1/products")
public class ProductController {

    private final ProductService productService;

    // get all products api
    //offset based pagintaion
    @GetMapping
    public ResponseEntity<PaginatedResponse<YtProductDto>> getAll(
        @RequestParam(required = false) String search,
        @RequestParam(required = false) Boolean live,
        @RequestParam(required = false) Boolean outOfStock,
        @RequestParam(required = false) Double minPrice,
        @RequestParam(required = false) Double maxPrice,
        @PageableDefault(size = 10, sort = "productId", direction = Sort.Direction.DESC) Pageable pageable
    ) {
        PaginatedResponse<YtProductDto> page = productService.getAll(
            search,
            live,
            outOfStock,
            minPrice,
            maxPrice,
            pageable);
        return new ResponseEntity<>(page, HttpStatus.OK);
    }



    // scroll-based pagination endpoint using ScrollPosition api
    @GetMapping("/scroll")
    public ResponseEntity<ScrollResponse<YtProductDto>>getAllWithScroll(
        @RequestParam(required = false) String search,
        @RequestParam(required = false) Boolean live,
        @RequestParam(required = false) Boolean outOfStock,
        @RequestParam(required = false) Double minPrice,
        @RequestParam(required = false) Double maxPrice,
        @RequestParam(required = false) String scrollId,
        @RequestParam(defaultValue = "10") int pageSize,
        @RequestParam(defaultValue = "productId") String sortBy,
        @RequestParam(defaultValue = "DESC") String sortDirection

    ) {
        ScrollResponse<YtProductDto> response = productService.getAllWithScroll(
                search,
                live,
                outOfStock,
                minPrice,
                maxPrice,
                scrollId,
                pageSize,
                sortBy,
                sortDirection
        );
return  new ResponseEntity<>(response,HttpStatus.OK);
    }
}
