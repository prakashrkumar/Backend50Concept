package com.backendConcept.BackendConcept.impl;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.backendConcept.BackendConcept.entities.PaginatedResponse;
import com.backendConcept.BackendConcept.entities.Product;
import com.backendConcept.BackendConcept.entities.YtProductDto;
import com.backendConcept.BackendConcept.repositries.ProductRepository;
import com.backendConcept.BackendConcept.services.ProductService;
import com.backendConcept.BackendConcept.services.SpecificationService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;
    private final ModelMapper modelMapper;
    private final SpecificationService specificationService;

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
}
