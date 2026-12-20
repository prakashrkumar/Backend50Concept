package com.backendConcept.BackendConcept.entities;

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
public class YtProductDto {
    private  Long productId;
    private  String title;
    private String description;
    private String short_description;
    private double price;
    private boolean live;
    private boolean outOfStock;


     
}
