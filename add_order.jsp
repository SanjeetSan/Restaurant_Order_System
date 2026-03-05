<!DOCTYPE html>
<html>
<head>
<title>Add Order</title>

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
	<div class="container">
		<h2>Add Order</h2>
		<form action="../addOrder" method="post">
			Customer Name: <input type="text" name="customerName"> 
			Table Number: <input type="number" name="tableNumber"> 
			Items: <input type="text" name="items"> 
			Total Bill: <input type="number" step="0.01" name="totalBill">
			<button type="submit">Add Order</button>
		</form>
		<br> <a href="../index.jsp">Back</a>
	</div>
</body>
</html>