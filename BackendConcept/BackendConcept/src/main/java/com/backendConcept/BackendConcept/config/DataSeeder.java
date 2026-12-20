package com.backendConcept.BackendConcept.config;

import java.util.ArrayList;
import java.util.List;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.backendConcept.BackendConcept.entities.Product;
import com.backendConcept.BackendConcept.repositries.ProductRepository;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class DataSeeder implements CommandLineRunner {

    private final ProductRepository productRepository;

    @Override
    public void run(String... args) {

        // Only seed if table is empty
        if (productRepository.count() > 0) {
            System.out.println("Data already exists, skipping seed.");
            return;
        }

        String[] categories = {"Electronics", "Clothing", "Books", "Sports", "Home & Kitchen"};
        String[] adjectives = {"Premium", "Classic", "Modern", "Smart", "Ultra", "Pro", "Lite", "Max", "Mini", "Eco"};
        String[] items     = {"Laptop", "T-Shirt", "Novel", "Shoes", "Blender", "Watch", "Headphones",
                              "Jacket", "Notebook", "Mixer", "Camera", "Jeans", "Earbuds", "Kettle", "Bag",
                              "Tablet", "Cap", "Cookbook", "Gloves", "Toaster"};

        List<Product> products = new ArrayList<>();

        for (int i = 1; i <= 100; i++) {
            String adj  = adjectives[i % adjectives.length];
            String item = items[i % items.length];

            Product p = new Product();
            p.setTitle(adj + " " + item + " " + i);
            p.setDescription("This is a detailed description for " + adj + " " + item + " model " + i
                    + ". High quality product with great features.");
            p.setShort_description(adj + " " + item + " — best in class.");
            p.setPrice(Math.round((99.99 + (i * 10.5)) * 100.0) / 100.0);
            p.setLive(i % 5 != 0);           // every 5th product is not live
            p.setOutOfStock(i % 7 == 0);     // every 7th product is out of stock
            p.setImageUrl(null);             // cloud storage not wired yet

            products.add(p);
        }

        productRepository.saveAll(products);
        System.out.println("✅ 100 products seeded successfully.");
    }
}
