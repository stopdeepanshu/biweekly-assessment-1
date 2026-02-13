package Entity;

import Exception.InvalidUserException;
import Service.HealthcareServices;

public class Admin extends User {

    public Admin(String id, String name, String email) {
        super(id, name, email);
    }

    @Override
    public void displayDashboard() {
        System.out.println("\n===== ADMIN DASHBOARD =====");
        System.out.println("1. Add Doctor");
        System.out.println("2. Remove Doctor");
        System.out.println("3. View Doctors");
        System.out.println("4. Logout");
    }

    public void addDoctor(HealthcareServices service,
                          Doctor doctor)
            throws InvalidUserException {
        service.addDoctor(doctor);
    }

    public void removeDoctor(HealthcareServices service,
                             String doctorId)
            throws InvalidUserException {
        service.removeDoctor(doctorId);
    }
}
