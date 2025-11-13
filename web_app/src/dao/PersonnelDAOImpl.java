package dao;

import model.Personnel;
import util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class PersonnelDAOImpl implements PersonnelDAO {

    private static final String INSERT_SQL = "INSERT INTO personnel (name, role, contact_info) VALUES (?, ?, ?)";
    private static final String SELECT_ALL_SQL = "SELECT id, name, role, contact_info FROM personnel";
    private static final String SELECT_BY_ID_SQL = "SELECT id, name, role, contact_info FROM personnel WHERE id = ?";

    @Override
    public void addPersonnel(Personnel personnel) {
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement stmt = connection.prepareStatement(INSERT_SQL)) {
            stmt.setString(1, personnel.getName());
            stmt.setString(2, personnel.getRole());
            stmt.setString(3, personnel.getContactInfo());
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Failed to insert personnel", e);
        }
    }

    @Override
    public List<Personnel> getAllPersonnel() {
        List<Personnel> personnelList = new ArrayList<>();
        try (Connection connection = DBConnection.getConnection();
             Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(SELECT_ALL_SQL)) {
            while (rs.next()) {
                Personnel personnel = new Personnel();
                personnel.setId(rs.getInt("id"));
                personnel.setName(rs.getString("name"));
                personnel.setRole(rs.getString("role"));
                personnel.setContactInfo(rs.getString("contact_info"));
                personnelList.add(personnel);
            }
        } catch (SQLException e) {
            throw new RuntimeException("Failed to fetch personnel records", e);
        }
        return personnelList;
    }

    @Override
    public Personnel getPersonnelById(int personnelId) {
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement stmt = connection.prepareStatement(SELECT_BY_ID_SQL)) {
            stmt.setInt(1, personnelId);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                Personnel personnel = new Personnel();
                personnel.setId(rs.getInt("id"));
                personnel.setName(rs.getString("name"));
                personnel.setRole(rs.getString("role"));
                personnel.setContactInfo(rs.getString("contact_info"));
                return personnel;
            }
        } catch (SQLException e) {
            throw new RuntimeException("Failed to fetch personnel with id " + personnelId, e);
        }
        return null;
    }
}
