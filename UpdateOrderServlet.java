package com.restaurant.servlet;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import com.restaurant.dao.OrderDAO;
import com.restaurant.dao.OrderDAOImpl;
import com.restaurant.model.Order;

@WebServlet("/updateOrder")
public class UpdateOrderServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int orderId = Integer.parseInt(request.getParameter("orderId"));
        String customerName = request.getParameter("customerName");
        int tableNumber = Integer.parseInt(request.getParameter("tableNumber"));
        String items = request.getParameter("items");
        double totalBill = Double.parseDouble(request.getParameter("totalBill"));

        Order order = new Order(orderId, customerName, tableNumber, items, totalBill);

        OrderDAO dao = new OrderDAOImpl();
        dao.updateOrder(order);

        response.sendRedirect("viewOrder");
    }
}