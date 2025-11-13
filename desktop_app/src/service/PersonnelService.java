package service;

import dao.PersonnelDAO;
import dao.PersonnelDAOImpl;
import model.Personnel;
import java.util.List;
import java.sql.SQLException;

public class PersonnelService {
    private PersonnelDAO personnelDAO;

    public PersonnelService() {
        this.personnelDAO = new PersonnelDAOImpl();
    }

    public boolean addPersonnel(Personnel personnel) {
        try {
            return personnelDAO.addPersonnel(personnel);
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public Personnel getPersonnelById(int personnelId) {
        try {
            return personnelDAO.getPersonnelById(personnelId);
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    public List<Personnel> getAllPersonnel() {
        try {
            return personnelDAO.getAllPersonnel();
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    public boolean updatePersonnel(Personnel personnel) {
        try {
            return personnelDAO.updatePersonnel(personnel);
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean deletePersonnel(int personnelId) {
        try {
            return personnelDAO.deletePersonnel(personnelId);
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}