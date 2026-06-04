package com.neu.ecommerce.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.neu.ecommerce.entity.Product;
import com.neu.ecommerce.mapper.ProductMapper;
import com.neu.ecommerce.service.ProductService;

@Service
public class ProductServiceImpl implements ProductService {

    @Autowired
    private ProductMapper productMapper;

    @Override
    public List<Product> listAll() {
        return productMapper.selectProductWithCategory();
    }

    @Override
    public List<Product> listByName(String name) {
        return productMapper.selectProductWithCategoryByName(name);
    }

    @Override
    public Product getById(Integer id) {
        return productMapper.selectProductWithCategoryById(id);
    }

    @Override
    public boolean add(Product product) {
        product.setId(getNextId(productMapper.selectAllIds()));
        return productMapper.insert(product) > 0;
    }

    @Override
    public boolean update(Product product) {
        return productMapper.updateById(product) > 0;
    }

    @Override
    public boolean deleteById(Integer id) {
        return productMapper.deleteById(id) > 0;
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
