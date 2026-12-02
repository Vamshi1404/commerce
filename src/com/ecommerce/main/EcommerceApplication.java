package com.ecommerce.main;

import java.util.*;
import com.ecommerce.customer.Customer;
import com.ecommerce.product.*;
import com.ecommerce.cart.*;
import com.ecommerce.payment.*;
import com.ecommerce.order.*;
import com.ecommerce.service.*;
import com.ecommerce.repository.*;
import com.ecommerce.exception.*;
import com.ecommerce.util.OrderReport;

public class EcommerceApplication
{
    public static void main(String[] args)
    {
        Scanner input = new Scanner(System.in);
        try
        {
            Customer customer = new Customer("Asha", "asha@example.com");
            ProductRepository<Product> products = new ProductRepository<>();
            Product phone = new Electronics("Phone", 20000, 5, 4.5, 12);
            Product shirt = new Clothing("Shirt", 1000, 10, 4.0, "M");
            Product book = new Book("Java Basics", 500, 8, 4.2, "Ravi");
            products.addProduct(phone);
            products.addProduct(shirt);
            products.addProduct(book);
            ProductService productService = new ProductService(products);
            System.out.println("Products:");
            List<Product> productList = products.findAll();
            Collections.sort(productList);
            System.out.println(productService.toString(productList));
            System.out.println("Search by ID: " + productService.search(phone.getProductId()));
            System.out.println("Search by name:");
            System.out.println(productService.toString(productService.search("shirt", true)));
            System.out.println("Search by price:");
            System.out.println(productService.toString(productService.search(500, 1000)));
            productService.sortByPrice(productList);
            System.out.println("Sorted by price:");
            System.out.println(productService.toString(productList));
            productService.sortByRating(productList);
            System.out.println("Sorted by rating:");
            System.out.println(productService.toString(productList));
            ShoppingCart<CartItem> cart = new ShoppingCart<>();
            CartService cartService = new CartService();
            cartService.addItem(cart, phone, 1);
            cartService.addItem(cart, book, 2);
            System.out.println(cart);
            System.out.println("Cart total: " + cartService.calculateTotal(cart));
            double total = cartService.applyCoupon(cart, "SAVE10");
            System.out.println("Total after coupon: " + total);
            System.out.println("Choose payment: 1 for UPI, 2 for card, 3 for net banking");
            String choice = input.nextLine();
            Payment payment;
            if (choice.equals("1"))
                payment = new UPI();
            else if (choice.equals("2"))
                payment = new CreditCard();
            else if (choice.equals("3"))
                payment = new NetBanking();
            else
                throw new PaymentFailedException("Invalid payment choice");
            OrderRepository<Order> orders = new OrderRepository<>();
            OrderService orderService = new OrderService(orders);
            Order order = new Order(customer, total, cart.getItems());
            orderService.placeOrder(order, payment);
            orderService.processNextOrder();
            System.out.println("Order history:");
            for (Order saved : orders.findAll())
                System.out.println(saved);
            System.out.println("Order report:");
            System.out.println(new OrderReport().toString(orders.findAll()));
        }
        catch (OutOfStockException | InvalidCouponException | PaymentFailedException | IllegalArgumentException e)
        {
            System.out.println(e.getMessage());
        }
        finally
        {
            input.close();
        }
    }
}
