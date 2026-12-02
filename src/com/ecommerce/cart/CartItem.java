package com.ecommerce.cart;

import com.ecommerce.product.Product;

public class CartItem
{
    private Product product;
    private int quantity;
    public CartItem(Product product, int quantity)
    {
        if (product == null || quantity <= 0)
            throw new IllegalArgumentException("Product and positive quantity required");
        this.product = product;
        this.quantity = quantity;
    }
    public Product getProduct()
    {
        return product;
    }
    public int getQuantity()
    {
        return quantity;
    }
    public void setProduct(Product product)
    {
        if (product == null)
            throw new IllegalArgumentException("Product required");
        this.product = product;
    }
    public void setQuantity(int quantity)
    {
        if (quantity <= 0)
            throw new IllegalArgumentException("Positive quantity required");
        this.quantity = quantity;
    }
    public double calculateSubtotal()
    {
        return (product.getPrice() - product.calculateDiscount()) * quantity;
    }
    public String toString()
    {
        return product.getName() + " x " + quantity + " = " + calculateSubtotal();
    }
}
