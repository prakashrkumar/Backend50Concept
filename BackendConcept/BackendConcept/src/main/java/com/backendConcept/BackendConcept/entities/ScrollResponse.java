package com.backendConcept.BackendConcept.entities;

import java.util.List;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
@Getter
@Setter
@Builder
public class ScrollResponse<T> {
    private List<T>items;
    // it helps to fetch the nextpage record
    private  String scrollId;
    private boolean hasNext;
    private int pageSize;
}
