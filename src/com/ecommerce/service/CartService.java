package com.ecommerce.service;

import com.ecommerce.cart.ShoppingCart;

import com.ecommerce.cart.CartItem;

import com.ecommerce.exception.InvalidCouponException;

import com.ecommerce.exception.OutOfStockException;

import com.ecommerce.inventory.InventoryService;

import com.ecommerce.product.Product;

public class CartService
{
    private final InventoryService inventory = new InventoryService();
    public void addItem(ShoppingCart<CartItem> cart, Product product, int quantity) throws OutOfStockException
    {
        long totalQty = quantity;
        for (CartItem item : cart.getItems())
            if (item.getProduct() == product) totalQty += item.getQuantity();
        if (quantity <= 0 || totalQty > Integer.MAX_VALUE)
            throw new OutOfStockException("Requested quantity is unavailable");
        inventory.checkStock(product, (int) totalQty);
        cart.addItem(new CartItem(product, quantity));
    }
    public void removeItem(ShoppingCart<CartItem> cart, CartItem item)
    {
        cart.removeItem(item);
    }
    public double calculateTotal(ShoppingCart<CartItem> cart)
    {
        return cart.calculateTotal();
    }
    public double applyCoupon(ShoppingCart<CartItem> cart, String code) throws InvalidCouponException
    {
        if (!"SAVE10".equals(code))
            throw new InvalidCouponException("Invalid or expired coupon");
        return cart.calculateTotal() * 0.90;
    }
}
