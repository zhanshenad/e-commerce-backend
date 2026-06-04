package com.neu.ecommerce.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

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

import com.neu.ecommerce.entity.Orders;
import com.neu.ecommerce.service.CategoryService;
import com.neu.ecommerce.service.OrdersService;
import com.neu.ecommerce.service.ProductService;

@RestController
@RequestMapping("/order")
public class OrdersController {

    @Autowired
    private OrdersService ordersService;

    @Autowired
    private ProductService productService;

    @Autowired
    private CategoryService categoryService;

    @GetMapping("/list")
    public List<Orders> list(@RequestParam(required = false) String orderNo) {
        if (orderNo != null && !orderNo.isEmpty()) {
            return ordersService.listByOrderNo(orderNo);
        }
        return ordersService.listAll();
    }

    @GetMapping("/{id}")
    public Orders getById(@PathVariable Integer id) {
        return ordersService.getById(id);
    }

    @PostMapping
    public boolean add(@RequestBody Orders orders) {
        return ordersService.add(orders);
    }

    @PutMapping
    public boolean update(@RequestBody Orders orders) {
        return ordersService.update(orders);
    }

    @DeleteMapping("/{id}")
    public boolean delete(@PathVariable Integer id) {
        return ordersService.deleteById(id);
    }

    @GetMapping("/stats/category")
    public List<Map<String, Object>> categorySalesStats() {
        return ordersService.getCategorySalesStats();
    }

    @GetMapping("/stats/monthly")
    public List<Map<String, Object>> monthlySales() {
        return ordersService.getMonthlySales();
    }

    @GetMapping("/dashboard")
    public Map<String, Object> dashboard() {
        Map<String, Object> stats = new HashMap<>();
        stats.put("categoryCount", categoryService.listAll().size());
        stats.put("productCount", productService.listAll().size());
        List<Orders> orders = ordersService.listAll();
        stats.put("orderCount", orders.size());
        double totalSales = orders.stream()
            .filter(o -> o.getStatus() != null && o.getStatus() == 3)
            .mapToDouble(o -> o.getTotalPrice() != null ? o.getTotalPrice() : 0).sum();
        stats.put("totalSales", totalSales);
        return stats;
    }
}
