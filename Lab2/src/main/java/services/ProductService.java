/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package services;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import models.Product;

import models.ProductCategory;

/**
 *
 * @author vongk
 */
public class ProductService {

    private List<Product> products = new ArrayList<>();

    public void addProduct(Product p) {
        products.add(p);
    }

    public List<Product> getAll() {
        return products;
    }

    public Map<ProductCategory, Integer> countByCategory() {
        Map<ProductCategory, Integer> map = new HashMap<>();
        for (Product p : products) {
            map.put(p.getCategory(), map.getOrDefault(p.getCategory(), 0) + 1);
        }
        return map;
    }

    public Map<ProductCategory, Double> sumPriceByCategory() {
        Map<ProductCategory, Double> map = new HashMap<>();
        for (Product p : products) {
            map.put(p.getCategory(), map.getOrDefault(p.getCategory(), 0.0) + p.getPrice());
        }
        return map;
    }
}
