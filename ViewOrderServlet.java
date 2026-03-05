package com.restaurant.servlet;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import com.restaurant.dao.OrderDAO;
import com.restaurant.dao.OrderDAOImpl;
import com.restaurant.model.Order;

@WebServlet("/viewOrder")
public class ViewOrderServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        OrderDAO dao = new OrderDAOImpl();
        List<Order> list = dao.getAllOrders();

        request.setAttribute("orderList", list);
        request.getRequestDispatcher("view/view_orders.jsp")
               .forward(request, response);
    }
}