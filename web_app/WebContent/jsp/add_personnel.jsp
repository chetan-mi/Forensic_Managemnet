<!-- File path: WebContent/jsp/add_personnel.jsp -->

<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Add Personnel</title>
</head>
<body>
    <h2>Add Personnel</h2>
    <form action="AddPersonnelServlet" method="post">
        <label for="name">Name:</label>
        <input type="text" id="name" name="name" required/><br/><br/>
        <label for="role">Role:</label>
        <input type="text" id="role" name="role" required/><br/><br/>
        <label for="contact_info">Contact Info:</label>
        <input type="text" id="contact_info" name="contact_info" required/><br/><br/>
        <input type="submit" value="Add Personnel"/>
    </form>
</body>
</html>
