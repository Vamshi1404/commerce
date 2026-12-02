package com.ecommerce.repository;

import java.util.ArrayList;

import java.util.List;

import com.ecommerce.order.Order;

public class OrderRepository<T extends Order>
{
    private final List<T> orders = new ArrayList<>();
    public void save(T order)
    {
        orders.add(order);
    }
    public List<T> findAll()
    {
        return new ArrayList<>(orders);
    }
}
