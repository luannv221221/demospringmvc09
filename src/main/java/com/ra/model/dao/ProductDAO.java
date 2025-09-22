package com.ra.model.dao;

import com.ra.model.entity.Product;

import java.util.List;

public interface ProductDAO {
    List<Product> findAll();
    boolean save(Product product);
    List<Product> getProductWithPagination(int page, int size,String keyword);
    int count(String keyword);
}
