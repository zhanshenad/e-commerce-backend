package com.neu.ecommerce.mapper;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.neu.ecommerce.entity.Orders;

@Mapper
public interface OrdersMapper extends BaseMapper<Orders> {

    List<Orders> selectOrdersWithProduct();

    List<Orders> selectOrdersWithProductByOrderNo(String orderNo);

    Orders selectOrdersWithProductById(Integer id);

    List<Map<String, Object>> selectCategorySalesStats();

    List<Map<String, Object>> selectMonthlySales();

    @Select("SELECT id FROM orders ORDER BY id")
    List<Integer> selectAllIds();
}
