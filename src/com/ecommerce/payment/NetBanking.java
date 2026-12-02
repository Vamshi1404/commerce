package com.ecommerce.payment;

import com.ecommerce.exception.PaymentFailedException;

public class NetBanking implements Payment
{
    public boolean pay(double amount) throws PaymentFailedException
    {
        if (!Double.isFinite(amount) || amount <= 0)
            throw new PaymentFailedException("Payment amount must be positive");
        System.out.println("NetBanking payment simulated: " + amount);
        return true;
    }
}
