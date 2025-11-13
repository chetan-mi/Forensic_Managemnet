package service;

import dao.LabAnalysisDAO;
import dao.LabAnalysisDAOImpl;
import model.LabAnalysis;
import java.util.List;
import java.sql.SQLException;

public class LabAnalysisService {
    private LabAnalysisDAO labAnalysisDAO;

    public LabAnalysisService() {
        this.labAnalysisDAO = new LabAnalysisDAOImpl();
    }

    public boolean addLabAnalysis(LabAnalysis labAnalysis) {
        try {
            return labAnalysisDAO.addLabAnalysis(labAnalysis);
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public LabAnalysis getLabAnalysisById(int analysisId) {
        try {
            return labAnalysisDAO.getLabAnalysisById(analysisId);
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    public List<LabAnalysis> getLabAnalysisByEvidenceId(int evidenceId) {
        try {
            return labAnalysisDAO.getLabAnalysisByEvidenceId(evidenceId);
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    public List<LabAnalysis> getAllLabAnalysis() {
        try {
            return labAnalysisDAO.getAllLabAnalysis();
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    public boolean updateLabAnalysis(LabAnalysis labAnalysis) {
        try {
            return labAnalysisDAO.updateLabAnalysis(labAnalysis);
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean deleteLabAnalysis(int analysisId) {
        try {
            return labAnalysisDAO.deleteLabAnalysis(analysisId);
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}