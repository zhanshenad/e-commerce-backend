package com.neu.ecommerce.service;

import java.util.List;

import com.neu.ecommerce.entity.Product;

public interface ProductService {

    List<Product> listAll();

    List<Product> listByName(String name);

    Product getById(Integer id);

    boolean add(Product product);

    boolean update(Product product);

    boolean deleteById(Integer id);
}
