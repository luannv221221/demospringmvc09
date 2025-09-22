package com.ra.service;

import com.ra.model.entity.Product;

import java.util.List;

public interface ProductService {
    List<Product> findAll();
    boolean save(Product product);
    List<Product> getProductWithPagination(int page, int size, String keyword);
}
