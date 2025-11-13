package service;

import dao.EvidenceDAO;
import dao.EvidenceDAOImpl;
import model.Evidence;
import java.util.List;
import java.sql.SQLException;

public class EvidenceService {
    private EvidenceDAO evidenceDAO;

    public EvidenceService() {
        this.evidenceDAO = new EvidenceDAOImpl();
    }

    public boolean addEvidence(Evidence evidence) {
        try {
            return evidenceDAO.addEvidence(evidence);
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public Evidence getEvidenceById(int evidenceId) {
        try {
            return evidenceDAO.getEvidenceById(evidenceId);
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    public List<Evidence> getEvidenceByCaseId(int caseId) {
        try {
            return evidenceDAO.getEvidenceByCaseId(caseId);
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    public List<Evidence> getAllEvidence() {
        try {
            return evidenceDAO.getAllEvidence();
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    public boolean updateEvidence(Evidence evidence) {
        try {
            return evidenceDAO.updateEvidence(evidence);
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean deleteEvidence(int evidenceId) {
        try {
            return evidenceDAO.deleteEvidence(evidenceId);
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}