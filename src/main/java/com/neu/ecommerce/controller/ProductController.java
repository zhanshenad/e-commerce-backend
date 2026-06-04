package com.neu.ecommerce.controller;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.neu.ecommerce.entity.Product;
import com.neu.ecommerce.service.ProductService;

@RestController
@RequestMapping("/product")
public class ProductController {

    @Autowired
    private ProductService productService;

    @GetMapping("/list")
    public List<Product> list(@RequestParam(required = false) String name,
                              @RequestParam(required = false) Integer status) {
        List<Product> list;
        if (name != null && !name.isEmpty()) {
            list = productService.listByName(name);
        } else {
            list = productService.listAll();
        }
        if (status != null) {
            list = list.stream()
                    .filter(p -> status.equals(p.getStatus()))
                    .collect(Collectors.toList());
        }
        return list;
    }

    @GetMapping("/{id}")
    public Product getById(@PathVariable Integer id) {
        return productService.getById(id);
    }

    @PostMapping
    public boolean add(@RequestBody Product product) {
        return productService.add(product);
    }

    @PutMapping
    public boolean update(@RequestBody Product product) {
        return productService.update(product);
    }

    @DeleteMapping("/{id}")
    public boolean delete(@PathVariable Integer id) {
        return productService.deleteById(id);
    }
}
