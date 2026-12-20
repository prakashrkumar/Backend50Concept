package com.backendConcept.BackendConcept.entities;

import java.util.ArrayList;
import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PaginatedResponse<T> {
    private List<T>items;

    private long totalElements;
    private  int totalPages;
    private  int currentPage;
    private int pageSize;
    private boolean isLastPage;
    private  boolean isFirstPage;


    
}
