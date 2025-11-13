package dao;

import model.Personnel;
import util.DBUtil;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PersonnelDAOImpl implements PersonnelDAO {
    @Override
    public boolean addPersonnel(Personnel personnel) throws SQLException {
        String sql = "INSERT INTO personnel (name, role, department, contact_number, email) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setString(1, personnel.getName());
            stmt.setString(2, personnel.getRole());
            stmt.setString(3, personnel.getDepartment());
            stmt.setString(4, personnel.getContactNumber());
            stmt.setString(5, personnel.getEmail());

            int affectedRows = stmt.executeUpdate();

            if (affectedRows > 0) {
                try (ResultSet rs = stmt.getGeneratedKeys()) {
                    if (rs.next()) {
                        personnel.setPersonnelId(rs.getInt(1));
                    }
                }
                return true;
            }
            return false;
        }
    }

    @Override
    public Personnel getPersonnelById(int personnelId) throws SQLException {
        String sql = "SELECT * FROM personnel WHERE personnel_id = ?";
        Personnel personnel = null;

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, personnelId);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    personnel = new Personnel();
                    personnel.setPersonnelId(rs.getInt("personnel_id"));
                    personnel.setName(rs.getString("name"));
                    personnel.setRole(rs.getString("role"));
                    personnel.setDepartment(rs.getString("department"));
                    personnel.setContactNumber(rs.getString("contact_number"));
                    personnel.setEmail(rs.getString("email"));
                }
            }
        }
        return personnel;
    }

    @Override
    public List<Personnel> getAllPersonnel() throws SQLException {
        String sql = "SELECT * FROM personnel ORDER BY name";
        List<Personnel> personnelList = new ArrayList<>();

        try (Connection conn = DBUtil.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Personnel personnel = new Personnel();
                personnel.setPersonnelId(rs.getInt("personnel_id"));
                personnel.setName(rs.getString("name"));
                personnel.setRole(rs.getString("role"));
                personnel.setDepartment(rs.getString("department"));
                personnel.setContactNumber(rs.getString("contact_number"));
                personnel.setEmail(rs.getString("email"));

                personnelList.add(personnel);
            }
        }
        return personnelList;
    }

    @Override
    public boolean updatePersonnel(Personnel personnel) throws SQLException {
        String sql = "UPDATE personnel SET name = ?, role = ?, department = ?, contact_number = ?, email = ? WHERE personnel_id = ?";

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, personnel.getName());
            stmt.setString(2, personnel.getRole());
            stmt.setString(3, personnel.getDepartment());
            stmt.setString(4, personnel.getContactNumber());
            stmt.setString(5, personnel.getEmail());
            stmt.setInt(6, personnel.getPersonnelId());

            return stmt.executeUpdate() > 0;
        }
    }

    @Override
    public boolean deletePersonnel(int personnelId) throws SQLException {
        String sql = "DELETE FROM personnel WHERE personnel_id = ?";

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, personnelId);
            return stmt.executeUpdate() > 0;
        }
    }
}