package com.ecommerce.product;

public class Clothing extends Product
{
    private String size;
    public Clothing(String name, double price, int stock, double rating, String size)
    {
        super(name, price, stock, rating);
        this.size = size;
    }
    public String getSize()
    {
        return size;
    }
    public void setSize(String size)
    {
        this.size = size;
    }
    public double calculateDiscount()
    {
        return getPrice() * 0.15;
    }
}
