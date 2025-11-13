package dao;

import model.Evidence;
import util.DBUtil;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EvidenceDAOImpl implements EvidenceDAO {
    @Override
    public boolean addEvidence(Evidence evidence) throws SQLException {
        String sql = "INSERT INTO evidence (case_id, item_name, description, collection_date, location_found, storage_location, status) VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setInt(1, evidence.getCaseId());
            stmt.setString(2, evidence.getItemName());
            stmt.setString(3, evidence.getDescription());
            stmt.setDate(4, new java.sql.Date(evidence.getCollectionDate().getTime()));
            stmt.setString(5, evidence.getLocationFound());
            stmt.setString(6, evidence.getStorageLocation());
            stmt.setString(7, evidence.getStatus());

            int affectedRows = stmt.executeUpdate();

            if (affectedRows > 0) {
                try (ResultSet rs = stmt.getGeneratedKeys()) {
                    if (rs.next()) {
                        evidence.setEvidenceId(rs.getInt(1));
                    }
                }
                return true;
            }
            return false;
        }
    }

    @Override
    public Evidence getEvidenceById(int evidenceId) throws SQLException {
        String sql = "SELECT * FROM evidence WHERE evidence_id = ?";
        Evidence evidence = null;

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, evidenceId);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    evidence = new Evidence();
                    evidence.setEvidenceId(rs.getInt("evidence_id"));
                    evidence.setCaseId(rs.getInt("case_id"));
                    evidence.setItemName(rs.getString("item_name"));
                    evidence.setDescription(rs.getString("description"));
                    evidence.setCollectionDate(rs.getDate("collection_date"));
                    evidence.setLocationFound(rs.getString("location_found"));
                    evidence.setStorageLocation(rs.getString("storage_location"));
                    evidence.setStatus(rs.getString("status"));
                }
            }
        }
        return evidence;
    }

    @Override
    public List<Evidence> getEvidenceByCaseId(int caseId) throws SQLException {
        String sql = "SELECT * FROM evidence WHERE case_id = ? ORDER BY collection_date DESC";
        List<Evidence> evidenceList = new ArrayList<>();

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, caseId);

            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    Evidence evidence = new Evidence();
                    evidence.setEvidenceId(rs.getInt("evidence_id"));
                    evidence.setCaseId(rs.getInt("case_id"));
                    evidence.setItemName(rs.getString("item_name"));
                    evidence.setDescription(rs.getString("description"));
                    evidence.setCollectionDate(rs.getDate("collection_date"));
                    evidence.setLocationFound(rs.getString("location_found"));
                    evidence.setStorageLocation(rs.getString("storage_location"));
                    evidence.setStatus(rs.getString("status"));

                    evidenceList.add(evidence);
                }
            }
        }
        return evidenceList;
    }

    @Override
    public List<Evidence> getAllEvidence() throws SQLException {
        String sql = "SELECT * FROM evidence ORDER BY collection_date DESC";
        List<Evidence> evidenceList = new ArrayList<>();

        try (Connection conn = DBUtil.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Evidence evidence = new Evidence();
                evidence.setEvidenceId(rs.getInt("evidence_id"));
                evidence.setCaseId(rs.getInt("case_id"));
                evidence.setItemName(rs.getString("item_name"));
                evidence.setDescription(rs.getString("description"));
                evidence.setCollectionDate(rs.getDate("collection_date"));
                evidence.setLocationFound(rs.getString("location_found"));
                evidence.setStorageLocation(rs.getString("storage_location"));
                evidence.setStatus(rs.getString("status"));

                evidenceList.add(evidence);
            }
        }
        return evidenceList;
    }

    @Override
    public boolean updateEvidence(Evidence evidence) throws SQLException {
        String sql = "UPDATE evidence SET case_id = ?, item_name = ?, description = ?, collection_date = ?, location_found = ?, storage_location = ?, status = ? WHERE evidence_id = ?";

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, evidence.getCaseId());
            stmt.setString(2, evidence.getItemName());
            stmt.setString(3, evidence.getDescription());
            stmt.setDate(4, new java.sql.Date(evidence.getCollectionDate().getTime()));
            stmt.setString(5, evidence.getLocationFound());
            stmt.setString(6, evidence.getStorageLocation());
            stmt.setString(7, evidence.getStatus());
            stmt.setInt(8, evidence.getEvidenceId());

            return stmt.executeUpdate() > 0;
        }
    }

    @Override
    public boolean deleteEvidence(int evidenceId) throws SQLException {
        String sql = "DELETE FROM evidence WHERE evidence_id = ?";

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, evidenceId);
            return stmt.executeUpdate() > 0;
        }
    }
}