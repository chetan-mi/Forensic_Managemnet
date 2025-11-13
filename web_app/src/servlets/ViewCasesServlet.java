package servlets;

import dao.CaseDAO;
import dao.CaseDAOImpl;
import model.Case;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

public class ViewCasesServlet extends HttpServlet {
    private transient CaseDAO caseDAO;

    @Override
    public void init() throws ServletException {
        caseDAO = new CaseDAOImpl();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        List<Case> cases = caseDAO.getAllCases();
        request.setAttribute("caseList", cases);
        RequestDispatcher dispatcher = request.getRequestDispatcher("view_cases.jsp");
        dispatcher.forward(request, response);
    }
}
