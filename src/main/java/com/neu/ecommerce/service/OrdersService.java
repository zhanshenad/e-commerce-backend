package com.neu.ecommerce.service;

import java.util.List;
import java.util.Map;

import com.neu.ecommerce.entity.Orders;

public interface OrdersService {

    List<Orders> listAll();

    List<Orders> listByOrderNo(String orderNo);

    Orders getById(Integer id);

    boolean add(Orders orders);

    boolean update(Orders orders);

    boolean deleteById(Integer id);

    List<Map<String, Object>> getCategorySalesStats();

    List<Map<String, Object>> getMonthlySales();
}
