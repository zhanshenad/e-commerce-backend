package com.neu.ecommerce.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.neu.ecommerce.entity.Product;

@Mapper
public interface ProductMapper extends BaseMapper<Product> {

    List<Product> selectProductWithCategory();

    List<Product> selectProductWithCategoryByName(String name);

    Product selectProductWithCategoryById(Integer id);

    @Select("SELECT id FROM product ORDER BY id")
    List<Integer> selectAllIds();
}
