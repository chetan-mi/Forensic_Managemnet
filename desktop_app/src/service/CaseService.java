package service;

import dao.CaseDAO;
import dao.CaseDAOImpl;
import model.Case;
import java.util.List;
import java.sql.SQLException;

public class CaseService {
    private CaseDAO caseDAO;

    public CaseService() {
        this.caseDAO = new CaseDAOImpl();
    }

    public boolean addCase(Case forensicCase) {
        try {
            return caseDAO.addCase(forensicCase);
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public Case getCaseById(int caseId) {
        try {
            return caseDAO.getCaseById(caseId);
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    public List<Case> getAllCases() {
        try {
            return caseDAO.getAllCases();
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    public boolean updateCase(Case forensicCase) {
        try {
            return caseDAO.updateCase(forensicCase);
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean deleteCase(int caseId) {
        try {
            return caseDAO.deleteCase(caseId);
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}