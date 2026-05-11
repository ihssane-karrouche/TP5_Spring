<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<body>
<h2>Products</h2>
<a href="<c:url value='/products/new' />">Add New Product</a>
<table border="1">
    <tr>
        <th>ID</th><th>Name</th><th>Price</th><th>Category</th><th>Actions</th>
    </tr>
    <c:forEach var="p" items="${products}">
        <tr>
            <td>${p.id}</td>
            <td>${p.name}</td>
            <td>${p.price}</td>
            <td>${p.category.name}</td>
            <td><a href="<c:url value='/products/delete/${p.id}' />">Delete</a></td>
        </tr>
    </c:forEach>
</table>
</body>
</html>
