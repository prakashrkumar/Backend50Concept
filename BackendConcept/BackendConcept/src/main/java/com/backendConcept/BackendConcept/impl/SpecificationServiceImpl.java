package com.backendConcept.BackendConcept.impl;

import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import com.backendConcept.BackendConcept.entities.Product;
import com.backendConcept.BackendConcept.services.SpecificationService;

import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;

import java.util.ArrayList;
import java.util.List;

@Service
public class SpecificationServiceImpl implements SpecificationService {

    @Override
    public Specification<Product> search(String search, Boolean live, Boolean outOfStock, Double minPrice,
            Double maxPrice) {

        return (
            Root<Product> root, CriteriaQuery<?> query, CriteriaBuilder cb
        ) -> {
            // implementation of specification
            // multiple predicates
            List<Predicate> predicates = new ArrayList<>();

            // working for search
            if (search != null && !search.isBlank()) {
                String like = "%" + search.toLowerCase() + "%";
                predicates.add(cb.like(cb.lower(root.get("title")), like));
            }

            if (outOfStock != null) {
                predicates.add(cb.equal(root.get("outOfStock"), outOfStock));
            }

            if (live != null) {
                predicates.add(cb.equal(root.get("live"), live));
            }

            if (minPrice != null) {
                predicates.add(cb.greaterThanOrEqualTo(root.get("price"), minPrice));
            }

            if (maxPrice != null) {
                predicates.add(cb.lessThanOrEqualTo(root.get("price"), maxPrice));
            }

            // category per laga sekte hai
            return cb.and(predicates.toArray(new Predicate[0]));
        };
    }
}
