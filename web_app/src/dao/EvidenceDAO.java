// File path: src/dao/EvidenceDAO.java

package dao;

import java.util.List;
import model.Evidence;

public interface EvidenceDAO {
    void addEvidence(Evidence evidence);
    List<Evidence> getAllEvidence();
    Evidence getEvidenceById(int evidenceId);
}
