package com.neu.ecommerce.service;

import java.util.List;

import com.neu.ecommerce.entity.Category;

public interface CategoryService {

    List<Category> listAll();

    List<Category> listByName(String name);

    Category getById(Integer id);

    boolean add(Category category);

    boolean update(Category category);

    boolean deleteById(Integer id);
}
