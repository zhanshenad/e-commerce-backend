package com.neu.ecommerce.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.neu.ecommerce.entity.Category;

@Mapper
public interface CategoryMapper extends BaseMapper<Category> {

    List<Category> selectAllWithProducts();

    List<Category> selectListByName(String name);

    @Select("SELECT id FROM category ORDER BY id")
    List<Integer> selectAllIds();
}
