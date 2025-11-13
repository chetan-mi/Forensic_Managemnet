package model;

import java.util.Date;

public class LabAnalysis {
    private int analysisId;
    private int evidenceId;
    private int analystId;
    private String analysisType;
    private Date startDate;
    private Date completionDate;
    private String results;
    private String status;

    public LabAnalysis() {}

    public LabAnalysis(int evidenceId, int analystId, String analysisType,
                       Date startDate, Date completionDate,
                       String results, String status) {
        this.evidenceId = evidenceId;
        this.analystId = analystId;
        this.analysisType = analysisType;
        this.startDate = startDate;
        this.completionDate = completionDate;
        this.results = results;
        this.status = status;
    }

    // Getters and setters
    public int getAnalysisId() { return analysisId; }
    public void setAnalysisId(int analysisId) { this.analysisId = analysisId; }
    public int getEvidenceId() { return evidenceId; }
    public void setEvidenceId(int evidenceId) { this.evidenceId = evidenceId; }
    public int getAnalystId() { return analystId; }
    public void setAnalystId(int analystId) { this.analystId = analystId; }
    public String getAnalysisType() { return analysisType; }
    public void setAnalysisType(String analysisType) { this.analysisType = analysisType; }
    public Date getStartDate() { return startDate; }
    public void setStartDate(Date startDate) { this.startDate = startDate; }
    public Date getCompletionDate() { return completionDate; }
    public void setCompletionDate(Date completionDate) { this.completionDate = completionDate; }
    public String getResults() { return results; }
    public void setResults(String results) { this.results = results; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    @Override
    public String toString() {
        return analysisType + " - " + status;
    }
}