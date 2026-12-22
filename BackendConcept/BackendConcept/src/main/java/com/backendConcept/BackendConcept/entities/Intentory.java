package com.backendConcept.BackendConcept.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "my_basket_inventory")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Intentory {
     @Id
     @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private  int quantity;
    @OneToOne
    private Product product;
    
}
