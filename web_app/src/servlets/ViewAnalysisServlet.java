package servlets;

import dao.AnalysisDAO;
import dao.AnalysisDAOImpl;
import model.Analysis;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

public class ViewAnalysisServlet extends HttpServlet {
    private transient AnalysisDAO analysisDAO;

    @Override
    public void init() throws ServletException {
        analysisDAO = new AnalysisDAOImpl();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        List<Analysis> analysisList = analysisDAO.getAllAnalysis();
        request.setAttribute("analysisList", analysisList);
        RequestDispatcher dispatcher = request.getRequestDispatcher("view_analysis.jsp");
        dispatcher.forward(request, response);
    }
}
