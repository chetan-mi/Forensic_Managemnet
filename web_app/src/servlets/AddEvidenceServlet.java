package servlets;

import dao.EvidenceDAO;
import dao.EvidenceDAOImpl;
import model.Evidence;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

public class AddEvidenceServlet extends HttpServlet {
    private transient EvidenceDAO evidenceDAO;

    @Override
    public void init() throws ServletException {
        evidenceDAO = new EvidenceDAOImpl();
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String description = request.getParameter("evidence_description");
        int caseId = Integer.parseInt(request.getParameter("case_id"));

        Evidence evidence = new Evidence();
        evidence.setDescription(description);
        evidence.setCaseId(caseId);

        evidenceDAO.addEvidence(evidence);
        response.sendRedirect("view_evidence.jsp");
    }
}
