<!-- File path: WebContent/jsp/view_cases.jsp -->

<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>View Cases</title>
</head>
<body>
    <h2>List of Cases</h2>
    <table border="1">
        <thead>
            <tr>
                <th>ID</th>
                <th>Case Number</th>
                <th>Details</th>
                <th>Status</th>
            </tr>
        </thead>
        <tbody>
            <%
                List<Case> caseList = (List<Case>) request.getAttribute("caseList");
                for (Case caseItem : caseList) {
            %>
            <tr>
                <td><%= caseItem.getId() %></td>
                <td><%= caseItem.getCaseNumber() %></td>
                <td><%= caseItem.getCaseDetails() %></td>
                <td><%= caseItem.getCaseStatus() %></td>
            </tr>
            <% } %>
        </tbody>
    </table>
</body>
</html>
