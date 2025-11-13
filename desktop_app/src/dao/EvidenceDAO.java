package dao;

import model.Evidence;
import java.util.List;
import java.sql.SQLException;

public interface EvidenceDAO {
    boolean addEvidence(Evidence evidence) throws SQLException;
    Evidence getEvidenceById(int evidenceId) throws SQLException;
    List<Evidence> getEvidenceByCaseId(int caseId) throws SQLException;
    List<Evidence> getAllEvidence() throws SQLException;
    boolean updateEvidence(Evidence evidence) throws SQLException;
    boolean deleteEvidence(int evidenceId) throws SQLException;
}