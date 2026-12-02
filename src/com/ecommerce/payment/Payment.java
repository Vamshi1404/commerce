package com.ecommerce.payment;

import com.ecommerce.exception.PaymentFailedException;

public interface Payment
{
    boolean pay(double amount) throws PaymentFailedException;
}
