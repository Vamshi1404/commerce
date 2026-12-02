package com.ecommerce.order;

import java.util.LinkedList;

import java.util.Queue;

import java.util.Map;

import java.util.LinkedHashMap;

import com.ecommerce.cart.CartItem;

import com.ecommerce.product.Product;

import com.ecommerce.payment.Payment;

import com.ecommerce.inventory.InventoryService;

import com.ecommerce.repository.OrderRepository;

import com.ecommerce.exception.OutOfStockException;

import com.ecommerce.exception.PaymentFailedException;

public class OrderService
{
    private final Queue<Order> pendingOrders = new LinkedList<>();
    private final InventoryService inventory = new InventoryService();
    private final OrderRepository<Order> repository;
    public OrderService(OrderRepository<Order> repository)
    {
        this.repository = repository;
    }
    public void placeOrder(Order order, Payment payment) throws PaymentFailedException, OutOfStockException
    {
        if (order == null || payment == null || !"NEW".equals(order.getStatus()))
            throw new IllegalArgumentException("Invalid order or payment");
        Map<Product, Integer> quantities = new LinkedHashMap<>();
        for (CartItem item : order.getItems())
        {
            int old = quantities.getOrDefault(item.getProduct(), 0);
            if (item.getQuantity() > Integer.MAX_VALUE - old)
                throw new OutOfStockException("Requested quantity is unavailable");
            quantities.put(item.getProduct(), old + item.getQuantity());
        }
        for (Map.Entry<Product, Integer> entry : quantities.entrySet())
            inventory.checkStock(entry.getKey(), entry.getValue());
        if (!payment.pay(order.getTotalAmount()))
            throw new PaymentFailedException("Payment failed");
        for (Map.Entry<Product, Integer> entry : quantities.entrySet())
            inventory.checkAndReduceStock(entry.getKey(), entry.getValue());
        order.markPending();
        pendingOrders.add(order);
        repository.save(order);
    }
    public void processNextOrder()
    {
        Order next = pendingOrders.poll();
        if (next != null)
        {
            next.markProcessed();
            System.out.println("Processed: " + next);
        }
    }
}
