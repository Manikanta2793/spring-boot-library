<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<!DOCTYPE html>
<html>
<head>
    <title>Update Book</title>
    <style>
        body { font-family: Arial; text-align: center; background: #f4f4f9; padding: 50px; }
        .form-box { background: white; padding: 20px; width: 300px; margin: 0 auto; border-radius: 8px; box-shadow: 0 0 10px rgba(0,0,0,0.1); }
        input { width: 90%; padding: 10px; margin: 10px 0; border: 1px solid #ccc; border-radius: 4px; }
        button { padding: 10px; width: 100%; background: #ffc107; color: black; border: none; cursor: pointer; }
    </style>
</head>
<body>
    <div class="form-box">
        <h2>Update Book</h2>
        <form:form action="/saveBook" modelAttribute="book" method="POST">
            
            <!-- We hide the IDs so the database knows WHICH book to update -->
            <form:hidden path="id" />
            <form:hidden path="author.id" />
            
            <label>Book Title:</label>
            <form:input path="title" required="required" />
            
            <label>Author Name:</label>
            <form:input path="author.name" required="required" />
            
            <button type="submit">Update Data</button>
        </form:form>
        <br>
        <a href="/">Back to Home</a>
    </div>
</body>
</html>
