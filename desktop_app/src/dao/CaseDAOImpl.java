package dao;

import model.Case;
import util.DBUtil;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CaseDAOImpl implements CaseDAO {
    @Override
    public boolean addCase(Case forensicCase) throws SQLException {
        String sql = "INSERT INTO cases (case_number, case_name, description, opened_date, status, assigned_officer) VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setString(1, forensicCase.getCaseNumber());
            stmt.setString(2, forensicCase.getCaseName());
            stmt.setString(3, forensicCase.getDescription());
            stmt.setDate(4, new java.sql.Date(forensicCase.getOpenedDate().getTime()));
            stmt.setString(5, forensicCase.getStatus());
            stmt.setString(6, forensicCase.getAssignedOfficer());

            int affectedRows = stmt.executeUpdate();

            if (affectedRows > 0) {
                try (ResultSet rs = stmt.getGeneratedKeys()) {
                    if (rs.next()) {
                        forensicCase.setCaseId(rs.getInt(1));
                    }
                }
                return true;
            }
            return false;
        }
    }

    @Override
    public Case getCaseById(int caseId) throws SQLException {
        String sql = "SELECT * FROM cases WHERE case_id = ?";
        Case forensicCase = null;

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, caseId);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    forensicCase = new Case();
                    forensicCase.setCaseId(rs.getInt("case_id"));
                    forensicCase.setCaseNumber(rs.getString("case_number"));
                    forensicCase.setCaseName(rs.getString("case_name"));
                    forensicCase.setDescription(rs.getString("description"));
                    forensicCase.setOpenedDate(rs.getDate("opened_date"));
                    forensicCase.setStatus(rs.getString("status"));
                    forensicCase.setAssignedOfficer(rs.getString("assigned_officer"));
                }
            }
        }
        return forensicCase;
    }

    @Override
    public List<Case> getAllCases() throws SQLException {
        String sql = "SELECT * FROM cases ORDER BY opened_date DESC";
        List<Case> cases = new ArrayList<>();

        try (Connection conn = DBUtil.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Case forensicCase = new Case();
                forensicCase.setCaseId(rs.getInt("case_id"));
                forensicCase.setCaseNumber(rs.getString("case_number"));
                forensicCase.setCaseName(rs.getString("case_name"));
                forensicCase.setDescription(rs.getString("description"));
                forensicCase.setOpenedDate(rs.getDate("opened_date"));
                forensicCase.setStatus(rs.getString("status"));
                forensicCase.setAssignedOfficer(rs.getString("assigned_officer"));

                cases.add(forensicCase);
            }
        }
        return cases;
    }

    @Override
    public boolean updateCase(Case forensicCase) throws SQLException {
        String sql = "UPDATE cases SET case_number = ?, case_name = ?, description = ?, opened_date = ?, status = ?, assigned_officer = ? WHERE case_id = ?";

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, forensicCase.getCaseNumber());
            stmt.setString(2, forensicCase.getCaseName());
            stmt.setString(3, forensicCase.getDescription());
            stmt.setDate(4, new java.sql.Date(forensicCase.getOpenedDate().getTime()));
            stmt.setString(5, forensicCase.getStatus());
            stmt.setString(6, forensicCase.getAssignedOfficer());
            stmt.setInt(7, forensicCase.getCaseId());

            return stmt.executeUpdate() > 0;
        }
    }

    @Override
    public boolean deleteCase(int caseId) throws SQLException {
        String sql = "DELETE FROM cases WHERE case_id = ?";

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, caseId);
            return stmt.executeUpdate() > 0;
        }
    }
}