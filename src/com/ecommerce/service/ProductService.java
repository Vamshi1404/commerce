package com.ecommerce.service;

import java.util.ArrayList;

import java.util.Comparator;

import java.util.List;

import com.ecommerce.product.Product;

import com.ecommerce.repository.ProductRepository;

public class ProductService
{
    private final ProductRepository<Product> repository;
    public ProductService(ProductRepository<Product> repository)
    {
        this.repository = repository;
    }
    public Product search(String productId)
    {
        return repository.findProduct(productId);
    }
    public List<Product> search(String name, boolean byName)
    {
        List<Product> found = new ArrayList<>();
        for (Product p : repository.findAll())
            if (p.getName().toLowerCase().contains(name.toLowerCase())) found.add(p);
        return found;
    }
    public List<Product> search(double min, double max)
    {
        List<Product> found = new ArrayList<>();
        for (Product p : repository.findAll())
            if (p.getPrice() >= min && p.getPrice() <= max) found.add(p);
        return found;
    }
    public String toString(List<? extends Product> products)
    {
        StringBuilder builder = new StringBuilder();
        for (Product p : products)
        {
            if (builder.length() > 0)
                builder.append(System.lineSeparator());
            builder.append(p);
        }
        return builder.toString();
    }
    public void sortByPrice(List<Product> products)
    {
        products.sort(Comparator.comparingDouble(Product::getPrice));
    }
    public void sortByRating(List<Product> products)
    {
        products.sort(Comparator.comparingDouble(Product::getRating));
    }
}
