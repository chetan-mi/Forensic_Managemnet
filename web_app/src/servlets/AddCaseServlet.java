package servlets;

import dao.CaseDAO;
import dao.CaseDAOImpl;
import model.Case;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

public class AddCaseServlet extends HttpServlet {
    private transient CaseDAO caseDAO;

    @Override
    public void init() throws ServletException {
        caseDAO = new CaseDAOImpl();
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String caseNumber = request.getParameter("case_number");
        String caseDetails = request.getParameter("case_details");
        String caseStatus = request.getParameter("case_status");

        Case newCase = new Case();
        newCase.setCaseNumber(caseNumber);
        newCase.setCaseDetails(caseDetails);
        newCase.setCaseStatus(caseStatus);

        caseDAO.addCase(newCase);
        response.sendRedirect("view_cases.jsp");
    }
}
