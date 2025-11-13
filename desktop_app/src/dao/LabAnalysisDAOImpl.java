package dao;

import model.LabAnalysis;
import util.DBUtil;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class LabAnalysisDAOImpl implements LabAnalysisDAO {
    @Override
    public boolean addLabAnalysis(LabAnalysis labAnalysis) throws SQLException {
        String sql = "INSERT INTO lab_analysis (evidence_id, analyst_id, analysis_type, start_date, completion_date, results, status) VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setInt(1, labAnalysis.getEvidenceId());
            stmt.setInt(2, labAnalysis.getAnalystId());
            stmt.setString(3, labAnalysis.getAnalysisType());
            stmt.setDate(4, new java.sql.Date(labAnalysis.getStartDate().getTime()));
            stmt.setDate(5, labAnalysis.getCompletionDate() != null ?
                    new java.sql.Date(labAnalysis.getCompletionDate().getTime()) : null);
            stmt.setString(6, labAnalysis.getResults());
            stmt.setString(7, labAnalysis.getStatus());

            int affectedRows = stmt.executeUpdate();

            if (affectedRows > 0) {
                try (ResultSet rs = stmt.getGeneratedKeys()) {
                    if (rs.next()) {
                        labAnalysis.setAnalysisId(rs.getInt(1));
                    }
                }
                return true;
            }
            return false;
        }
    }

    @Override
    public LabAnalysis getLabAnalysisById(int analysisId) throws SQLException {
        String sql = "SELECT * FROM lab_analysis WHERE analysis_id = ?";
        LabAnalysis labAnalysis = null;

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, analysisId);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    labAnalysis = new LabAnalysis();
                    labAnalysis.setAnalysisId(rs.getInt("analysis_id"));
                    labAnalysis.setEvidenceId(rs.getInt("evidence_id"));
                    labAnalysis.setAnalystId(rs.getInt("analyst_id"));
                    labAnalysis.setAnalysisType(rs.getString("analysis_type"));
                    labAnalysis.setStartDate(rs.getDate("start_date"));
                    labAnalysis.setCompletionDate(rs.getDate("completion_date"));
                    labAnalysis.setResults(rs.getString("results"));
                    labAnalysis.setStatus(rs.getString("status"));
                }
            }
        }
        return labAnalysis;
    }

    @Override
    public List<LabAnalysis> getLabAnalysisByEvidenceId(int evidenceId) throws SQLException {
        String sql = "SELECT * FROM lab_analysis WHERE evidence_id = ? ORDER BY start_date DESC";
        List<LabAnalysis> labAnalysisList = new ArrayList<>();

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, evidenceId);

            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    LabAnalysis labAnalysis = new LabAnalysis();
                    labAnalysis.setAnalysisId(rs.getInt("analysis_id"));
                    labAnalysis.setEvidenceId(rs.getInt("evidence_id"));
                    labAnalysis.setAnalystId(rs.getInt("analyst_id"));
                    labAnalysis.setAnalysisType(rs.getString("analysis_type"));
                    labAnalysis.setStartDate(rs.getDate("start_date"));
                    labAnalysis.setCompletionDate(rs.getDate("completion_date"));
                    labAnalysis.setResults(rs.getString("results"));
                    labAnalysis.setStatus(rs.getString("status"));

                    labAnalysisList.add(labAnalysis);
                }
            }
        }
        return labAnalysisList;
    }

    @Override
    public List<LabAnalysis> getAllLabAnalysis() throws SQLException {
        String sql = "SELECT * FROM lab_analysis ORDER BY start_date DESC";
        List<LabAnalysis> labAnalysisList = new ArrayList<>();

        try (Connection conn = DBUtil.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                LabAnalysis labAnalysis = new LabAnalysis();
                labAnalysis.setAnalysisId(rs.getInt("analysis_id"));
                labAnalysis.setEvidenceId(rs.getInt("evidence_id"));
                labAnalysis.setAnalystId(rs.getInt("analyst_id"));
                labAnalysis.setAnalysisType(rs.getString("analysis_type"));
                labAnalysis.setStartDate(rs.getDate("start_date"));
                labAnalysis.setCompletionDate(rs.getDate("completion_date"));
                labAnalysis.setResults(rs.getString("results"));
                labAnalysis.setStatus(rs.getString("status"));

                labAnalysisList.add(labAnalysis);
            }
        }
        return labAnalysisList;
    }

    @Override
    public boolean updateLabAnalysis(LabAnalysis labAnalysis) throws SQLException {
        String sql = "UPDATE lab_analysis SET evidence_id = ?, analyst_id = ?, analysis_type = ?, start_date = ?, completion_date = ?, results = ?, status = ? WHERE analysis_id = ?";

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, labAnalysis.getEvidenceId());
            stmt.setInt(2, labAnalysis.getAnalystId());
            stmt.setString(3, labAnalysis.getAnalysisType());
            stmt.setDate(4, new java.sql.Date(labAnalysis.getStartDate().getTime()));
            stmt.setDate(5, labAnalysis.getCompletionDate() != null ?
                    new java.sql.Date(labAnalysis.getCompletionDate().getTime()) : null);
            stmt.setString(6, labAnalysis.getResults());
            stmt.setString(7, labAnalysis.getStatus());
            stmt.setInt(8, labAnalysis.getAnalysisId());

            return stmt.executeUpdate() > 0;
        }
    }

    @Override
    public boolean deleteLabAnalysis(int analysisId) throws SQLException {
        String sql = "DELETE FROM lab_analysis WHERE analysis_id = ?";

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, analysisId);
            return stmt.executeUpdate() > 0;
        }
    }
}