package com.restaurant.servlet;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import com.restaurant.dao.OrderDAO;
import com.restaurant.dao.OrderDAOImpl;

@WebServlet("/deleteOrder")
public class DeleteOrderServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int id = Integer.parseInt(request.getParameter("id"));

        OrderDAO dao = new OrderDAOImpl();
        dao.deleteOrder(id);

        response.sendRedirect("viewOrder");
    }
}