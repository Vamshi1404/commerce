package com.ecommerce.order;

import java.time.LocalDateTime;

import java.util.ArrayList;

import java.util.List;

import com.ecommerce.cart.CartItem;

import com.ecommerce.customer.Customer;

public class Order
{
    private static int nextId;
    static
    {
        nextId = 1;
    }
    private final String orderId;
    private Customer customer;
    private double totalAmount;
    private String status;
    private LocalDateTime orderDate;
    private List<CartItem> items;
    public Order(Customer customer, double totalAmount, List<? extends CartItem> items)
    {
        if (customer == null || !Double.isFinite(totalAmount) || totalAmount <= 0 || items == null || items.isEmpty())
            throw new IllegalArgumentException("Invalid order");
        this.orderId = "O" + nextId++;
        this.customer = customer;
        this.totalAmount = totalAmount;
        this.items = new ArrayList<>(items);
        this.status = "NEW";
        this.orderDate = LocalDateTime.now();
    }
    public String getOrderId()
    {
        return orderId;
    }
    public Customer getCustomer()
    {
        return customer;
    }
    public double getTotalAmount()
    {
        return totalAmount;
    }
    public String getStatus()
    {
        return status;
    }
    public LocalDateTime getOrderDate()
    {
        return orderDate;
    }
    public List<CartItem> getItems()
    {
        return new ArrayList<>(items);
    }
    public void setCustomer(Customer customer)
    {
        if (customer == null)
            throw new IllegalArgumentException("Customer required");
        this.customer = customer;
    }
    public void setTotalAmount(double totalAmount)
    {
        if (!Double.isFinite(totalAmount) || totalAmount <= 0)
            throw new IllegalArgumentException("Invalid total amount");
        this.totalAmount = totalAmount;
    }
    public void setStatus(String status)
    {
        if (status == null || status.trim().isEmpty())
            throw new IllegalArgumentException("Status required");
        this.status = status;
    }
    public void setOrderDate(LocalDateTime orderDate)
    {
        if (orderDate == null)
            throw new IllegalArgumentException("Order date required");
        this.orderDate = orderDate;
    }
    public void setItems(List<? extends CartItem> items)
    {
        if (items == null || items.isEmpty())
            throw new IllegalArgumentException("Items required");
        this.items = new ArrayList<>(items);
    }
    void markPending()
    {
        status = "PENDING";
    }
    void markProcessed()
    {
        status = "PROCESSED";
    }
    public String toString()
    {
        return orderId + " - " + customer.getName() + " - total: " + totalAmount + " - " + status + " - " + orderDate;
    }
}
