<!-- File path: WebContent/jsp/add_analysis.jsp -->

<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Add Analysis</title>
</head>
<body>
    <h2>Add Analysis</h2>
    <form action="AddAnalysisServlet" method="post">
        <label for="analysis_details">Analysis Details:</label>
        <textarea id="analysis_details" name="analysis_details" required></textarea><br/><br/>
        <label for="case_id">Case ID:</label>
        <input type="text" id="case_id" name="case_id" required/><br/><br/>
        <input type="submit" value="Add Analysis"/>
    </form>
</body>
</html>
