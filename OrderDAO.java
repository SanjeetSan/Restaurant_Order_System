package com.restaurant.dao;

import java.util.List;
import com.restaurant.model.Order;

public interface OrderDAO {

    boolean addOrder(Order order);

    List<Order> getAllOrders();

    boolean updateOrder(Order order);

    boolean deleteOrder(int orderId);

    Order getOrderById(int orderId);
}