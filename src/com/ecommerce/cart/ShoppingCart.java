package com.ecommerce.cart;

import java.util.ArrayList;

import java.util.List;

public class ShoppingCart<T extends CartItem>
{
    private final List<T> items = new ArrayList<>();
    public void addItem(T item)
    {
        items.add(item);
    }
    public void removeItem(T item)
    {
        items.remove(item);
    }
    public List<T> getItems()
    {
        return new ArrayList<>(items);
    }
    public double calculateTotal()
    {
        double total = 0;
        for (T item : items)
        total += item.calculateSubtotal();
        return total;
    }
    @Override
    public String toString()
    {
        StringBuilder builder = new StringBuilder();
        for (T item : items)
        {
            if (builder.length() > 0)
                builder.append(System.lineSeparator());
            builder.append(item);
        }
        return builder.toString();
    }
}
