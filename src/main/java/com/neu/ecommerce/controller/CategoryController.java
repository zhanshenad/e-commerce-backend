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

import com.neu.ecommerce.entity.Category;
import com.neu.ecommerce.service.CategoryService;

@RestController
@RequestMapping("/category")
public class CategoryController {

    @Autowired
    private CategoryService categoryService;

    @GetMapping("/list")
    public List<Category> list(@RequestParam(required = false) String name,
                               @RequestParam(required = false) Integer status) {
        List<Category> list;
        if (name != null && !name.isEmpty()) {
            list = categoryService.listByName(name);
        } else {
            list = categoryService.listAll();
        }
        if (status != null) {
            list = list.stream()
                    .filter(c -> status.equals(c.getStatus()))
                    .collect(Collectors.toList());
        }
        return list;
    }

    @GetMapping("/{id}")
    public Category getById(@PathVariable Integer id) {
        return categoryService.getById(id);
    }

    @PostMapping
    public boolean add(@RequestBody Category category) {
        return categoryService.add(category);
    }

    @PutMapping
    public boolean update(@RequestBody Category category) {
        return categoryService.update(category);
    }

    @DeleteMapping("/{id}")
    public boolean delete(@PathVariable Integer id) {
        return categoryService.deleteById(id);
    }
}
