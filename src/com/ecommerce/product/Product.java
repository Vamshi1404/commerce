package com.ecommerce.product;

public abstract class Product implements Comparable<Product>
{
    private static int nextId;
    static
    {
        nextId = 1;
    }
    private final String productId;
    private String name;
    private double price;
    private int stock;
    private double rating;
    public Product(String name, double price, int stock, double rating)
    {
        if (name == null || name.trim().isEmpty() || !Double.isFinite(price) || price < 0 || stock < 0 || !Double.isFinite(rating) || rating < 0 || rating > 5)
            throw new IllegalArgumentException("Invalid product details");
        this.productId = String.format("P%04d", nextId++);
        this.name = name;
        this.price = price;
        this.stock = stock;
        this.rating = rating;
    }
    public String getProductId()
    {
        return productId;
    }
    public String getName()
    {
        return name;
    }
    public double getPrice()
    {
        return price;
    }
    public int getStock()
    {
        return stock;
    }
    public double getRating()
    {
        return rating;
    }
    public void setName(String name)
    {
        if (name == null || name.trim().isEmpty())
            throw new IllegalArgumentException("Invalid product name");
        this.name = name;
    }
    public void setPrice(double price)
    {
        if (!Double.isFinite(price) || price < 0)
            throw new IllegalArgumentException("Invalid product price");
        this.price = price;
    }
    public void setStock(int stock)
    {
        if (stock < 0)
            throw new IllegalArgumentException("Invalid stock");
        this.stock = stock;
    }
    public void setRating(double rating)
    {
        if (!Double.isFinite(rating) || rating < 0 || rating > 5)
            throw new IllegalArgumentException("Invalid product rating");
        this.rating = rating;
    }
    public abstract double calculateDiscount();
    public void reduceStock(int quantity)
    {
        if (quantity <= 0 || quantity > stock)
            throw new IllegalArgumentException("Invalid quantity");
        stock -= quantity;
    }
    public int compareTo(Product other)
    {
        return productId.compareTo(other.productId);
    }
    public String toString()
    {
        return productId + " - " + name + " - price: " + price + " - stock: " + stock + " - rating: " + rating;
    }
}
