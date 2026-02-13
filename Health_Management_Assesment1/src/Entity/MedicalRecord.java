package Entity;

import java.time.LocalDate;

public class MedicalRecord {

    private String recordId;
    private String diagnosis;
    private LocalDate recordDate;

    public MedicalRecord(String recordId,
                         String diagnosis,
                         LocalDate recordDate) {
        this.recordId = recordId;
        this.diagnosis = diagnosis;
        this.recordDate = recordDate;
    }

    public String getRecordId() { return recordId; }
    public String getDiagnosis() { return diagnosis; }
    public LocalDate getRecordDate() { return recordDate; }
}
