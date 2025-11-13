package dao;

import model.Personnel;
import java.util.List;
import java.sql.SQLException;

public interface PersonnelDAO {
    boolean addPersonnel(Personnel personnel) throws SQLException;
    Personnel getPersonnelById(int personnelId) throws SQLException;
    List<Personnel> getAllPersonnel() throws SQLException;
    boolean updatePersonnel(Personnel personnel) throws SQLException;
    boolean deletePersonnel(int personnelId) throws SQLException;
}