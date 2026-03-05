package com.restaurant.servlet;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import com.restaurant.dao.OrderDAO;
import com.restaurant.dao.OrderDAOImpl;
import com.restaurant.model.Order;

@WebServlet("/addOrder")
public class AddOrderServlet extends HttpServlet {

	protected void doPost(HttpServletRequest request, HttpServletResponse response)throws ServletException, IOException {
		
		String customerName = request.getParameter("customerName");
		int tableNumber = Integer.parseInt(request.getParameter("tableNumber"));
		String items = request.getParameter("items");
		double totalBill = Double.parseDouble(request.getParameter("totalBill"));

		Order order = new Order(customerName, tableNumber, items, totalBill);

		OrderDAO dao = new OrderDAOImpl();
		boolean status = dao.addOrder(order);

		if (status) 
			response.sendRedirect("viewOrder");
		else 
			response.getWriter().println("Error adding order");
	}
}