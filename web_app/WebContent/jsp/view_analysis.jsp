<!-- File path: WebContent/jsp/view_analysis.jsp -->

<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>View Analysis</title>
</head>
<body>
    <h2>List of Analysis</h2>
    <table border="1">
        <thead>
            <tr>
                <th>ID</th>
                <th>Analysis Details</th>
                <th>Case ID</th>
            </tr>
        </thead>
        <tbody>
            <%
                List<Analysis> analysisList = (List<Analysis>) request.getAttribute("analysisList");
                for (Analysis analysis : analysisList) {
            %>
            <tr>
                <td><%= analysis.getId() %></td>
                <td><%= analysis.getAnalysisDetails() %></td>
                <td><%= analysis.getCaseId() %></td>
            </tr>
            <% } %>
        </tbody>
    </table>
</body>
</html>
