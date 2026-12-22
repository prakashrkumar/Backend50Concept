package com.backendConcept.BackendConcept.entities;

import java.util.LinkedHashSet;
import java.util.Set;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Index;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "my_basket_products",
    indexes = {
        @Index(name = "idx_product_price",         columnList = "price"),
        @Index(name = "idx_product_live",           columnList = "live"),
        @Index(name = "idx_product_out_of_stock",   columnList = "outOfStock"),
        @Index(name = "idx_product_title",          columnList = "title"),
        @Index(name = "idx_product_short_desc",     columnList = "short_description"),
        // composite index — add when needed
    }
)
public class Product extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long productId;

    private String title;
    private String description;
    private String short_description;
    private double price;
    private boolean live;

    // bad practice — ideally use stock count
    private boolean outOfStock;

    // multiple images per product via cloud storage (aws, cloudinary, imagekit)
    @ManyToOne(fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    private FileMetaData imageUrl;

    @ManyToMany
    @JoinTable(
        name = "product_category",
        joinColumns = @JoinColumn(name = "product_id"),
        inverseJoinColumns = @JoinColumn(name = "category_id")
    )
    private Set<Category> categories = new LinkedHashSet<>();

    private Integer quantity;
}
