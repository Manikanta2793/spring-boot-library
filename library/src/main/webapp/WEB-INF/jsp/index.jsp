<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <title>Library Restaurant</title>
    <style>
        body { font-family: Arial, sans-serif; background-color: #f4f4f9; text-align: center; padding: 20px; }
        table { margin: 0 auto; border-collapse: collapse; width: 60%; background: white; }
        th, td { border: 1px solid #ddd; padding: 10px; text-align: left; }
        th { background-color: #007BFF; color: white; }
        .btn { padding: 10px 15px; background: #28a745; color: white; text-decoration: none; border-radius: 5px; }
        .btn-edit { background: #ffc107; color: black; }
    </style>
</head>
<body>
    <h1>Welcome to the Library!</h1>
    <a href="/showNewBookForm" class="btn">Add New Book & Author</a>
    <br><br>
    
    <table>
        <thead>
            <tr>
                <th>Book Title</th>
                <th>Author Name</th>
                <th>Actions</th>
            </tr>
        </thead>
        <tbody>
            <!-- This loop acts like a waiter bringing each book to the table -->
            <c:forEach var="book" items="${listBooks}">
                <tr>
                    <td>${book.title}</td>
                    <td>${book.author.name}</td>
                    <td>
                        <a href="/showFormForUpdate/${book.id}" class="btn btn-edit">Edit</a>
                    </td>
                </tr>
            </c:forEach>
        </tbody>
    </table>
</body>
</html>
