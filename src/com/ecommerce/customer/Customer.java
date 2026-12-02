package com.ecommerce.customer;

public class Customer
{
    private static int nextId;
    static
    {
        nextId = 1;
    }
    private final String customerId;
    private String name;
    private String email;
    public Customer(String name, String email)
    {
        this.customerId = "C" + nextId++;
        this.name = name;
        this.email = email;
    }
    public String getCustomerId()
    {
        return customerId;
    }
    public String getName()
    {
        return name;
    }
    public String getEmail()
    {
        return email;
    }
    public void setName(String name)
    {
        this.name = name;
    }
    public void setEmail(String email)
    {
        this.email = email;
    }
    @Override
    public String toString()
    {
        return customerId + " - " + name + " - " + email;
    }
}
