<%@ page import="java.util.List"%>
<%@ page import="com.restaurant.model.Order"%>
<!DOCTYPE html>
<html>
<head>
<title>View Orders</title>
<style>
body {
    font-family: Arial;
    background-color: #f2f2f2;
}

h2 {
    color: #333;
}

table {
    border-collapse: collapse;
    width: 100%;
    background-color: white;
}

th, td {
    border: 1px solid #ccc;
    padding: 8px;
}

th {
    background-color: #4CAF50;
    color: white;
}

button, input[type="submit"] {
    padding: 5px 10px;
    background-color: #4CAF50;
    color: white;
    border: none;
}

a {
    color: #4CAF50;
}
</style>
<style>
body {
	font-family: Arial;
	background-color: #f4f6f8;
}
.container {
	width: 800px;
	margin: 50px auto;
	background: white;
	padding: 20px;
	border-radius: 6px;
}
table {
	width: 100%;
	border-collapse: collapse;
}
th, td {
	padding: 8px;
	border: 1px solid #ddd;
	text-align: center;
}
th {
	background-color: #3498db;
	color: white;
}
a.button {
	padding: 5px 8px;
	background-color: #e74c3c;
	color: white;
	text-decoration: none;
	border-radius: 4px;
}
a.update {
	background-color: #f39c12;
}
</style>
</head>
<body>
	<div class="container">
		<h2>All Orders</h2>
		<table>
			<tr>
				<th>ID</th>
				<th>Name</th>
				<th>Table</th>
				<th>Items</th>
				<th>Total</th>
				<th>Actions</th>
			</tr>
			<%
			List<Order> list = (List<Order>) request.getAttribute("orderList");
			if (list != null) {
				for (Order o : list) {
			%>
			<tr>
				<td><%=o.getOrderId()%></td>
				<td><%=o.getCustomerName()%></td>
				<td><%=o.getTableNumber()%></td>
				<td><%=o.getItems()%></td>
				<td><%=o.getTotalBill()%></td>
				<td>
				    <!-- UPDATE -->
				    <a href="<%= request.getContextPath() %>/view/update_order.jsp?id=<%= o.getOrderId() %>">
				        Update
				    </a>
				
				    <!-- DELETE -->
				    <a href="<%= request.getContextPath() %>/deleteOrder?id=<%= o.getOrderId() %>">
				        Delete
				    </a>
				</td>
			</tr>
			<%
			}
			}
			%>
		</table>
		<br>
		<br> <a class="button" href="add_order.jsp">Add New Order</a> 
			 <a class="button update" href="../index.jsp">Home</a>
	</div>

</body>
</html>