package com.example.zepto;

import java.util.ArrayList;
import java.util.List;

public class OrderManager {
    private static OrderManager instance;
    private List<Order> orderHistory = new ArrayList<>();

    private OrderManager() {}

    public static synchronized OrderManager getInstance() {
        if (instance == null) instance = new OrderManager();
        return instance;
    }

    public void addOrder(Order order) { orderHistory.add(0, order); }
    public List<Order> getOrderHistory() { return orderHistory; }
}