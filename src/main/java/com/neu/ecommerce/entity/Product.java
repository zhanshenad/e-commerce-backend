package com.neu.ecommerce.entity;

import java.time.LocalDateTime;
import java.util.List;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;

public class Product {
    @TableId(type = IdType.INPUT)
    private Integer id;
    private String name;
    private Double price;
    private Integer stock;
    private String description;
    private Integer categoryId;
    private Integer status;
    private LocalDateTime createTime;

    // 多对一：商品所属的分类
    @TableField(exist = false)
    private Category category;

    // 一对多：一个商品包含多个订单
    @TableField(exist = false)
    private List<Orders> orderList;

    public Product() {}

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public Double getPrice() { return price; }
    public void setPrice(Double price) { this.price = price; }
    public Integer getStock() { return stock; }
    public void setStock(Integer stock) { this.stock = stock; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public Integer getCategoryId() { return categoryId; }
    public void setCategoryId(Integer categoryId) { this.categoryId = categoryId; }
    public Integer getStatus() { return status; }
    public void setStatus(Integer status) { this.status = status; }
    public LocalDateTime getCreateTime() { return createTime; }
    public void setCreateTime(LocalDateTime createTime) { this.createTime = createTime; }
    public Category getCategory() { return category; }
    public void setCategory(Category category) { this.category = category; }
    public List<Orders> getOrderList() { return orderList; }
    public void setOrderList(List<Orders> orderList) { this.orderList = orderList; }
}
