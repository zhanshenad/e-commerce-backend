package com.neu.ecommerce.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.neu.ecommerce.entity.Category;
import com.neu.ecommerce.mapper.CategoryMapper;
import com.neu.ecommerce.service.CategoryService;

@Service
public class CategoryServiceImpl implements CategoryService {

    @Autowired
    private CategoryMapper categoryMapper;

    @Override
    public List<Category> listAll() {
        return categoryMapper.selectAllWithProducts();
    }

    @Override
    public List<Category> listByName(String name) {
        return categoryMapper.selectListByName(name);
    }

    @Override
    public Category getById(Integer id) {
        return categoryMapper.selectById(id);
    }

    @Override
    public boolean add(Category category) {
        category.setId(getNextId(categoryMapper.selectAllIds()));
        return categoryMapper.insert(category) > 0;
    }

    @Override
    public boolean update(Category category) {
        return categoryMapper.updateById(category) > 0;
    }

    @Override
    public boolean deleteById(Integer id) {
        return categoryMapper.deleteById(id) > 0;
    }

    private Integer getNextId(List<Integer> ids) {
        int nextId = 1;
        for (int id : ids) {
            if (nextId < id) break;
            nextId = id + 1;
        }
        return nextId;
    }
}
