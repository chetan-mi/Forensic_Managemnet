<!-- File path: WebContent/jsp/view_personnel.jsp -->

<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>View Personnel</title>
</head>
<body>
    <h2>List of Personnel</h2>
    <table border="1">
        <thead>
            <tr>
                <th>ID</th>
                <th>Name</th>
                <th>Role</th>
                <th>Contact Info</th>
            </tr>
        </thead>
        <tbody>
            <%
                List<Personnel> personnelList = (List<Personnel>) request.getAttribute("personnelList");
                for (Personnel personnel : personnelList) {
            %>
            <tr>
                <td><%= personnel.getId() %></td>
                <td><%= personnel.getName() %></td>
                <td><%= personnel.getRole() %></td>
                <td><%= personnel.getContactInfo() %></td>
            </tr>
            <% } %>
        </tbody>
    </table>
</body>
</html>
