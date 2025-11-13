package dao;

import model.Case;
import util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class CaseDAOImpl implements CaseDAO {

    private static final String INSERT_SQL = "INSERT INTO cases (case_number, case_details, case_status) VALUES (?, ?, ?)";
    private static final String SELECT_ALL_SQL = "SELECT id, case_number, case_details, case_status FROM cases";
    private static final String SELECT_BY_ID_SQL = "SELECT id, case_number, case_details, case_status FROM cases WHERE id = ?";

    @Override
    public void addCase(Case caseObj) {
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement stmt = connection.prepareStatement(INSERT_SQL)) {
            stmt.setString(1, caseObj.getCaseNumber());
            stmt.setString(2, caseObj.getCaseDetails());
            stmt.setString(3, caseObj.getCaseStatus());
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Failed to insert case", e);
        }
    }

    @Override
    public List<Case> getAllCases() {
        List<Case> caseList = new ArrayList<>();
        try (Connection connection = DBConnection.getConnection();
             Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(SELECT_ALL_SQL)) {
            while (rs.next()) {
                Case caseObj = new Case();
                caseObj.setId(rs.getInt("id"));
                caseObj.setCaseNumber(rs.getString("case_number"));
                caseObj.setCaseDetails(rs.getString("case_details"));
                caseObj.setCaseStatus(rs.getString("case_status"));
                caseList.add(caseObj);
            }
        } catch (SQLException e) {
            throw new RuntimeException("Failed to fetch cases", e);
        }
        return caseList;
    }

    @Override
    public Case getCaseById(int caseId) {
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement stmt = connection.prepareStatement(SELECT_BY_ID_SQL)) {
            stmt.setInt(1, caseId);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                Case caseObj = new Case();
                caseObj.setId(rs.getInt("id"));
                caseObj.setCaseNumber(rs.getString("case_number"));
                caseObj.setCaseDetails(rs.getString("case_details"));
                caseObj.setCaseStatus(rs.getString("case_status"));
                return caseObj;
            }
        } catch (SQLException e) {
            throw new RuntimeException("Failed to fetch case with id " + caseId, e);
        }
        return null;
    }
}
