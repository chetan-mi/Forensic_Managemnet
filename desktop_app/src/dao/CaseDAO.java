package dao;

import model.Case;
import java.util.List;
import java.sql.SQLException;

public interface CaseDAO {
    boolean addCase(Case forensicCase) throws SQLException;
    Case getCaseById(int caseId) throws SQLException;
    List<Case> getAllCases() throws SQLException;
    boolean updateCase(Case forensicCase) throws SQLException;
    boolean deleteCase(int caseId) throws SQLException;
}