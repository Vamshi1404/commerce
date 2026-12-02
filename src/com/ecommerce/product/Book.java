package com.ecommerce.product;

public class Book extends Product
{
    private String author;
    public Book(String name, double price, int stock, double rating, String author)
    {
        super(name, price, stock, rating);
        this.author = author;
    }
    public String getAuthor()
    {
        return author;
    }
    public void setAuthor(String author)
    {
        this.author = author;
    }
    public double calculateDiscount()
    {
        return getPrice() * 0.05;
    }
}
