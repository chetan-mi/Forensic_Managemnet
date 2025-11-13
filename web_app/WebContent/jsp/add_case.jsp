<!-- File path: WebContent/jsp/add_case.jsp -->

<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Add Case</title>
</head>
<body>
    <h2>Add Case</h2>
    <form action="AddCaseServlet" method="post">
        <label for="case_number">Case Number:</label>
        <input type="text" id="case_number" name="case_number" required/><br/><br/>
        <label for="case_details">Case Details:</label>
        <textarea id="case_details" name="case_details" required></textarea><br/><br/>
        <label for="case_status">Case Status:</label>
        <input type="text" id="case_status" name="case_status" required/><br/><br/>
        <input type="submit" value="Add Case"/>
    </form>
</body>
</html>
