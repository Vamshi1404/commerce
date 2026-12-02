package com.ecommerce.repository;

import java.util.HashMap;

import java.util.ArrayList;

import java.util.List;

import java.util.Map;

import com.ecommerce.product.Product;

public class ProductRepository<T extends Product>
{
    private final Map<String, T> products = new HashMap<>();
    public void addProduct(T product)
    {
        products.put(product.getProductId(), product);
    }
    public T findProduct(String productId)
    {
        return products.get(productId);
    }
    public List<T> findAll()
    {
        return new ArrayList<>(products.values());
    }
    @Override
    public String toString()
    {
        StringBuilder builder = new StringBuilder();
        for (T product : products.values())
        {
            if (builder.length() > 0)
                builder.append(System.lineSeparator());
            builder.append(product);
        }
        return builder.toString();
    }
    public void deleteProduct(String productId)
    {
        products.remove(productId);
    }
}
