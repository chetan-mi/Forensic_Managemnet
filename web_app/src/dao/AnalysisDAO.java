package dao;

import java.util.List;
import model.Analysis;

public interface AnalysisDAO {
    void addAnalysis(Analysis analysis);
    List<Analysis> getAllAnalysis();
    Analysis getAnalysisById(int analysisId);
}
