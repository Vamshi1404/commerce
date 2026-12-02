package com.ecommerce.inventory;

import com.ecommerce.product.Product;

import com.ecommerce.exception.OutOfStockException;

public class InventoryService
{
    public void checkStock(Product product, int quantity) throws OutOfStockException
    {
        if (product == null || quantity <= 0 || quantity > product.getStock())
            throw new OutOfStockException("Requested quantity is unavailable");
    }
    public void checkAndReduceStock(Product product, int quantity) throws OutOfStockException
    {
        checkStock(product, quantity);
        product.reduceStock(quantity);
    }
}
