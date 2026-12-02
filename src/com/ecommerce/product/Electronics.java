package com.ecommerce.product;

public class Electronics extends Product
{
    private int warrantyMonths;
    public Electronics(String name, double price, int stock, double rating, int warrantyMonths)
    {
        super(name, price, stock, rating);
        this.warrantyMonths = warrantyMonths;
    }
    public int getWarrantyMonths()
    {
        return warrantyMonths;
    }
    public void setWarrantyMonths(int warrantyMonths)
    {
        this.warrantyMonths = warrantyMonths;
    }
    public double calculateDiscount()
    {
        return getPrice() * 0.10;
    }
}
