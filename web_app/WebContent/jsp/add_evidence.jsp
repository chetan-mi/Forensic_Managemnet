<!-- File path: WebContent/jsp/add_evidence.jsp -->

<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Add Evidence</title>
</head>
<body>
    <h2>Add Evidence</h2>
    <form action="AddEvidenceServlet" method="post">
        <label for="evidence_description">Evidence Description:</label>
        <textarea id="evidence_description" name="evidence_description" required></textarea><br/><br/>
        <label for="case_id">Case ID:</label>
        <input type="text" id="case_id" name="case_id" required/><br/><br/>
        <input type="submit" value="Add Evidence"/>
    </form>
</body>
</html>
