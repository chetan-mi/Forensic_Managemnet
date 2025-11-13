package dao;

import java.util.List;
import model.Case;

public interface CaseDAO {
    void addCase(Case caseObj);
    List<Case> getAllCases();
    Case getCaseById(int caseId);
}
