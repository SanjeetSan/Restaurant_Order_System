<%@ page import="com.restaurant.dao.*"%>
<%@ page import="com.restaurant.model.*"%>

<%
String idParam = request.getParameter("id");

if (idParam == null) {
	response.sendRedirect("../viewOrder");
	return;
}

int id = Integer.parseInt(idParam);
OrderDAO dao = new OrderDAOImpl();
Order order = dao.getOrderById(id);

if (order == null) {
	response.sendRedirect("../viewOrder");
	return;
}
%>

<!DOCTYPE html>
<html>
<head>
<title>Update Order</title>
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
</head>
<body>
	<h2>Update Order</h2>
	<form action="../updateOrder" method="post">
		<input type="hidden" name="orderId" value="<%=order.getOrderId()%>">
		Customer Name: <input type="text" name="customerName" value="<%=order.getCustomerName()%>"><br> <br>
		Table Number: <input type="number" name="tableNumber" value="<%=order.getTableNumber()%>"><br> <br>
		Items: <input type="text" name="items" value="<%=order.getItems()%>"><br><br> 
		Total Bill: <input type="number" step="0.01" name="totalBill" value="<%=order.getTotalBill()%>"><br><br> 
		<input type="submit" value="Update Order">
	</form>
	<br>
	<a href="../viewOrder">Back</a>

</body>
</html>