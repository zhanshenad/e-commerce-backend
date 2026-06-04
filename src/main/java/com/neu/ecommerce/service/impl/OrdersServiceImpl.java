package com.neu.ecommerce.service.impl;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.neu.ecommerce.entity.Orders;
import com.neu.ecommerce.entity.Product;
import com.neu.ecommerce.mapper.OrdersMapper;
import com.neu.ecommerce.mapper.ProductMapper;
import com.neu.ecommerce.service.OrdersService;

@Service
public class OrdersServiceImpl implements OrdersService {

    @Autowired
    private OrdersMapper ordersMapper;

    @Autowired
    private ProductMapper productMapper;

    @Override
    public List<Orders> listAll() {
        return ordersMapper.selectOrdersWithProduct();
    }

    @Override
    public List<Orders> listByOrderNo(String orderNo) {
        return ordersMapper.selectOrdersWithProductByOrderNo(orderNo);
    }

    @Override
    public Orders getById(Integer id) {
        return ordersMapper.selectOrdersWithProductById(id);
    }

    @Override
    public boolean add(Orders orders) {
        // 检查商品库存
        Product product = productMapper.selectById(orders.getProductId());
        if (product == null || product.getStock() < orders.getQuantity()) {
            return false;
        }
        // 扣减库存
        product.setStock(product.getStock() - orders.getQuantity());
        productMapper.updateById(product);
        // 创建订单
        orders.setId(getNextId(ordersMapper.selectAllIds()));
        return ordersMapper.insert(orders) > 0;
    }

    @Override
    public boolean update(Orders orders) {
        // 如果订单改为已取消状态(status=0)，恢复库存
        if (orders.getStatus() != null && orders.getStatus() == 4) {
            Orders oldOrder = ordersMapper.selectById(orders.getId());
            if (oldOrder != null && oldOrder.getStatus() != 4) {
                Product product = productMapper.selectById(oldOrder.getProductId());
                if (product != null) {
                    product.setStock(product.getStock() + oldOrder.getQuantity());
                    productMapper.updateById(product);
                }
            }
        }
        return ordersMapper.updateById(orders) > 0;
    }

    @Override
    public boolean deleteById(Integer id) {
        return ordersMapper.deleteById(id) > 0;
    }

    private Integer getNextId(List<Integer> ids) {
        int nextId = 1;
        for (int id : ids) {
            if (nextId < id) break;
            nextId = id + 1;
        }
        return nextId;
    }

    @Override
    public List<Map<String, Object>> getCategorySalesStats() {
        return ordersMapper.selectCategorySalesStats();
    }

    @Override
    public List<Map<String, Object>> getMonthlySales() {
        return ordersMapper.selectMonthlySales();
    }
}
