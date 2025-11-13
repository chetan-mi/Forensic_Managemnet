package dao;

import model.LabAnalysis;
import java.util.List;
import java.sql.SQLException;

public interface LabAnalysisDAO {
    boolean addLabAnalysis(LabAnalysis labAnalysis) throws SQLException;
    LabAnalysis getLabAnalysisById(int analysisId) throws SQLException;
    List<LabAnalysis> getLabAnalysisByEvidenceId(int evidenceId) throws SQLException;
    List<LabAnalysis> getAllLabAnalysis() throws SQLException;
    boolean updateLabAnalysis(LabAnalysis labAnalysis) throws SQLException;
    boolean deleteLabAnalysis(int analysisId) throws SQLException;
}