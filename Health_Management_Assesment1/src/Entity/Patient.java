package Entity;

import java.util.ArrayList;
import java.util.List;

public class Patient extends User {

	private List<MedicalRecord> medicalHistory;
	private List<Prescription> prescriptions;

	public Patient(String id, String name, String email) {
		super(id, name, email);
		medicalHistory = new ArrayList<>();
		prescriptions = new ArrayList<>();
	}

	public List<MedicalRecord> getMedicalHistory() {
		return medicalHistory;
	}

	public List<Prescription> getPrescriptions() {
		return prescriptions;
	}

	@Override
	public void displayDashboard() {
		System.out.println("Patient Dashboard");
	}
}
