package servlets;

import dao.EvidenceDAO;
import dao.EvidenceDAOImpl;
import model.Evidence;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

public class ViewEvidenceServlet extends HttpServlet {
    private transient EvidenceDAO evidenceDAO;

    @Override
    public void init() throws ServletException {
        evidenceDAO = new EvidenceDAOImpl();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        List<Evidence> evidenceList = evidenceDAO.getAllEvidence();
        request.setAttribute("evidenceList", evidenceList);
        RequestDispatcher dispatcher = request.getRequestDispatcher("view_evidence.jsp");
        dispatcher.forward(request, response);
    }
}
