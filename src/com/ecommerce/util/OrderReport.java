package com.ecommerce.util;

import java.util.List;

import com.ecommerce.order.Order;

public class OrderReport
{
    public String toString(List<? extends Order> orders)
    {
        StringBuilder builder = new StringBuilder();
        for (Order order : orders)
        {
            if (builder.length() > 0)
                builder.append(System.lineSeparator());
            builder.append(order);
        }
        return builder.toString();
    }
}
