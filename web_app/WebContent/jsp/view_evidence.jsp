<!-- File path: WebContent/jsp/view_evidence.jsp -->

<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>View Evidence</title>
</head>
<body>
    <h2>List of Evidence</h2>
    <table border="1">
        <thead>
            <tr>
                <th>ID</th>
                <th>Description</th>
                <th>Case ID</th>
            </tr>
        </thead>
        <tbody>
            <%
                List<Evidence> evidenceList = (List<Evidence>) request.getAttribute("evidenceList");
                for (Evidence evidence : evidenceList) {
            %>
            <tr>
                <td><%= evidence.getId() %></td>
                <td><%= evidence.getDescription() %></td>
                <td><%= evidence.getCaseId() %></td>
            </tr>
            <% } %>
        </tbody>
    </table>
</body>
</html>
