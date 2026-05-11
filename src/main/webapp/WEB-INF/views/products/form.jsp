<html>
<body>
<h2>Add Product</h2>
<form action="${pageContext.request.contextPath}/products/save" method="post">
    <label>
        Name
        <input type="text" name="name" required>
    </label>
    <br>
    <label>
        Price
        <input type="number" step="0.01" min="0" name="price" required>
    </label>
    <br>
    <button type="submit">Save</button>
    <a href="${pageContext.request.contextPath}/products">Cancel</a>
</form>
</body>
</html>
