package com.restaurant.dao;

import java.util.*;
import java.sql.*;

import com.restaurant.model.Order;
import com.restaurant.util.DBConnection;

public class OrderDAOImpl implements OrderDAO {
	private Connection con;

	public OrderDAOImpl() {
		con = DBConnection.getConnection();
	}

	@Override
	public boolean addOrder(Order order) {
		String ins = "insert into orders(customername,tablenumber,items,totalbill) values (?,?,?,?)";
		try {
			PreparedStatement ps = con.prepareStatement(ins);
			ps.setString(1, order.getCustomerName());
			ps.setInt(2, order.getTableNumber());
			ps.setString(3, order.getItems());
			ps.setDouble(4, order.getTotalBill());

			return ps.executeUpdate() > 0;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return false;
	}

	@Override
	public List<Order> getAllOrders() {
		List<Order> list = new ArrayList<>();
		String show = "select * from orders";
		try {
			Statement st = con.createStatement();
			ResultSet rs = st.executeQuery(show);

			while (rs.next()) {
				Order order = new Order(rs.getInt("orderid"), rs.getString("customername"), rs.getInt("tableNumber"),
						rs.getString("items"), rs.getDouble("totalBill"));
				list.add(order);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;
	}

	@Override
	public boolean updateOrder(Order order) {
		String sql = "UPDATE orders SET customername=?, tablenumber=?, items=?, totalbill=? WHERE orderid=?";
		try {
			PreparedStatement ps = con.prepareStatement(sql);
			ps.setString(1, order.getCustomerName());
			ps.setInt(2, order.getTableNumber());
			ps.setString(3, order.getItems());
			ps.setDouble(4, order.getTotalBill());
			ps.setInt(5, order.getOrderId());

			return ps.executeUpdate() > 0;

		} catch (SQLException e) {
			e.printStackTrace();
		}
		return false;
	}

	@Override
	public boolean deleteOrder(int orderId) {
		String sql = "DELETE FROM orders WHERE orderid=?";
		try {
			PreparedStatement ps = con.prepareStatement(sql);
			ps.setInt(1, orderId);
			return ps.executeUpdate() > 0;

		} catch (SQLException e) {
			e.printStackTrace();
		}
		return false;
	}

	@Override
	public Order getOrderById(int orderId) {
		String sql = "SELECT * FROM orders WHERE orderid=?";
		try {
			PreparedStatement ps = con.prepareStatement(sql);
			ps.setInt(1, orderId);
			ResultSet rs = ps.executeQuery();

			if (rs.next()) {
				return new Order(rs.getInt("orderid"), rs.getString("customername"), rs.getInt("tablenumber"),
						rs.getString("items"), rs.getDouble("totalbill"));
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}
		return null;
	}

}
