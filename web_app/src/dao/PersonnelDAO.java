package dao;

import java.util.List;
import model.Personnel;

public interface PersonnelDAO {
    void addPersonnel(Personnel personnel);
    List<Personnel> getAllPersonnel();
    Personnel getPersonnelById(int personnelId);
}
