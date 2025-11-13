package servlets;

import dao.AnalysisDAO;
import dao.AnalysisDAOImpl;
import model.Analysis;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

public class AddAnalysisServlet extends HttpServlet {
    private transient AnalysisDAO analysisDAO;

    @Override
    public void init() throws ServletException {
        analysisDAO = new AnalysisDAOImpl();
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        int caseId = Integer.parseInt(request.getParameter("case_id"));
        String analysisDetails = request.getParameter("analysis_details");

        Analysis analysis = new Analysis();
        analysis.setCaseId(caseId);
        analysis.setAnalysisDetails(analysisDetails);

        analysisDAO.addAnalysis(analysis);
        response.sendRedirect("view_analysis.jsp");
    }
}
