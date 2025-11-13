package dao;

import model.Evidence;
import util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class EvidenceDAOImpl implements EvidenceDAO {

    private static final String INSERT_SQL = "INSERT INTO evidence (evidence_description, case_id) VALUES (?, ?)";
    private static final String SELECT_ALL_SQL = "SELECT id, evidence_description, case_id FROM evidence";
    private static final String SELECT_BY_ID_SQL = "SELECT id, evidence_description, case_id FROM evidence WHERE id = ?";

    @Override
    public void addEvidence(Evidence evidence) {
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement stmt = connection.prepareStatement(INSERT_SQL)) {
            stmt.setString(1, evidence.getDescription());
            stmt.setInt(2, evidence.getCaseId());
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Failed to insert evidence", e);
        }
    }

    @Override
    public List<Evidence> getAllEvidence() {
        List<Evidence> evidenceList = new ArrayList<>();
        try (Connection connection = DBConnection.getConnection();
             Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(SELECT_ALL_SQL)) {
            while (rs.next()) {
                Evidence evidence = new Evidence();
                evidence.setId(rs.getInt("id"));
                evidence.setDescription(rs.getString("evidence_description"));
                evidence.setCaseId(rs.getInt("case_id"));
                evidenceList.add(evidence);
            }
        } catch (SQLException e) {
            throw new RuntimeException("Failed to fetch evidence records", e);
        }
        return evidenceList;
    }

    @Override
    public Evidence getEvidenceById(int evidenceId) {
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement stmt = connection.prepareStatement(SELECT_BY_ID_SQL)) {
            stmt.setInt(1, evidenceId);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                Evidence evidence = new Evidence();
                evidence.setId(rs.getInt("id"));
                evidence.setDescription(rs.getString("evidence_description"));
                evidence.setCaseId(rs.getInt("case_id"));
                return evidence;
            }
        } catch (SQLException e) {
            throw new RuntimeException("Failed to fetch evidence with id " + evidenceId, e);
        }
        return null;
    }
}
// File path: src/dao/EvidenceDAOImpl.java

