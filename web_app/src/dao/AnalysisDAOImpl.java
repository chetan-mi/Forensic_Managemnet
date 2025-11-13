package dao;

import model.Analysis;
import util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class AnalysisDAOImpl implements AnalysisDAO {

    private static final String INSERT_SQL = "INSERT INTO analysis (case_id, analysis_details) VALUES (?, ?)";
    private static final String SELECT_ALL_SQL = "SELECT id, case_id, analysis_details FROM analysis";
    private static final String SELECT_BY_ID_SQL = "SELECT id, case_id, analysis_details FROM analysis WHERE id = ?";

    @Override
    public void addAnalysis(Analysis analysis) {
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement stmt = connection.prepareStatement(INSERT_SQL)) {
            stmt.setInt(1, analysis.getCaseId());
            stmt.setString(2, analysis.getAnalysisDetails());
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Failed to insert analysis", e);
        }
    }

    @Override
    public List<Analysis> getAllAnalysis() {
        List<Analysis> analysisList = new ArrayList<>();
        try (Connection connection = DBConnection.getConnection();
             Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(SELECT_ALL_SQL)) {
            while (rs.next()) {
                Analysis analysis = new Analysis();
                analysis.setId(rs.getInt("id"));
                analysis.setCaseId(rs.getInt("case_id"));
                analysis.setAnalysisDetails(rs.getString("analysis_details"));
                analysisList.add(analysis);
            }
        } catch (SQLException e) {
            throw new RuntimeException("Failed to fetch analysis records", e);
        }
        return analysisList;
    }

    @Override
    public Analysis getAnalysisById(int analysisId) {
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement stmt = connection.prepareStatement(SELECT_BY_ID_SQL)) {
            stmt.setInt(1, analysisId);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                Analysis analysis = new Analysis();
                analysis.setId(rs.getInt("id"));
                analysis.setCaseId(rs.getInt("case_id"));
                analysis.setAnalysisDetails(rs.getString("analysis_details"));
                return analysis;
            }
        } catch (SQLException e) {
            throw new RuntimeException("Failed to fetch analysis with id " + analysisId, e);
        }
        return null;
    }
}
