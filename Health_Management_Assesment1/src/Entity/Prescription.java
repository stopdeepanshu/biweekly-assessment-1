package Entity;

import java.time.LocalDate;
import java.util.List;

public class Prescription {

    private String prescriptionId;
    private List<String> medicines;
    private LocalDate prescribedDate;

    public Prescription(String prescriptionId,
                        List<String> medicines,
                        LocalDate prescribedDate) {
        this.prescriptionId = prescriptionId;
        this.medicines = medicines;
        this.prescribedDate = prescribedDate;
    }

    public String getPrescriptionId() { return prescriptionId; }
    public List<String> getMedicines() { return medicines; }
    public LocalDate getPrescribedDate() { return prescribedDate; }
}
