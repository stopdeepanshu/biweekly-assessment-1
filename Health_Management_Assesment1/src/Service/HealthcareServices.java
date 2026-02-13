package Service;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.HashMap;
import java.util.Map;

import Entity.Appointment;
import Entity.Doctor;
import Entity.Patient;
import Exception.InvalidUserException;

public class HealthcareServices {

    private Map<String, Doctor> doctors = new HashMap<>();
    private Map<String, Patient> patients = new HashMap<>();
    private Map<String, Appointment> appointments = new HashMap<>();

    //Admin functioning

    public void addDoctor(Doctor doctor)
            throws InvalidUserException {

        if (doctors.containsKey(doctor.getId())) {
            throw new InvalidUserException("Doctor ID already exists!");
        }

        doctors.put(doctor.getId(), doctor);
        System.out.println("Doctor Added Successfully.");
    }

    public void removeDoctor(String doctorId)
            throws InvalidUserException {

        if (!doctors.containsKey(doctorId)) {
            throw new InvalidUserException("Doctor Not Found!");
        }

        doctors.remove(doctorId);
        System.out.println("Doctor Removed Successfully.");
    }

    public void viewAllDoctors() {

        if (doctors.isEmpty()) {
            System.out.println("No Doctors Available.");
            return;
        }

        doctors.values().forEach(doc ->
                System.out.println("ID: " + doc.getId()
                        + " | Name: " + doc.getName()
                        + " | Specialization: "
                        + doc.getSpecialization()
                        + " | Experience: "
                        + doc.getExperience()));
    }

    //Patient Functioning

    public void registerPatient(Patient patient)
            throws InvalidUserException {

        if (patients.containsKey(patient.getId())) {
            throw new InvalidUserException("Patient already exists!");
        }

        patients.put(patient.getId(), patient);
        System.out.println("Patient Registered Successfully.");
    }

    public Patient loginPatient(String id) {
        return patients.get(id);
    }

    public void bookAppointment(String appId,
                                String patientId,
                                String doctorId,
                                LocalDate date,
                                LocalTime time)
            throws Exception {

        if (date.isBefore(LocalDate.now())) {
            throw new Exception("Appointment cannot be in past!");
        }

        Patient patient = patients.get(patientId);
        Doctor doctor = doctors.get(doctorId);

        if (patient == null || doctor == null) {
            throw new Exception("Invalid Patient or Doctor!");
        }

        //Doctor cannot have 2 appointments same time
        boolean conflict = appointments.values().stream()
                .anyMatch(a ->
                        a.getDoctor().getId().equals(doctorId)
                                && a.getDate().equals(date)
                                && a.getTime().equals(time));

        if (conflict) {
            throw new Exception("Doctor already booked at this time!");
        }

        Appointment appointment =
                new Appointment(appId, patient, doctor, date, time);

        appointments.put(appId, appointment);

        System.out.println("Appointment Booked Successfully.");
    }

    public void cancelAppointment(String appId,
                                  String patientId)
            throws Exception {

        Appointment appointment = appointments.get(appId);

        if (appointment == null) {
            throw new Exception("Appointment not found!");
        }

        if (!appointment.getPatient()
                .getId().equals(patientId)) {
            throw new Exception(
                    "You cannot cancel someone else's appointment!");
        }

        appointments.remove(appId);
        System.out.println("Appointment Cancelled.");
    }

    public void viewPatientAppointments(String patientId) {

        appointments.values().stream()
                .filter(a -> a.getPatient()
                        .getId().equals(patientId))
                .forEach(a ->
                        System.out.println("Appointment ID: "
                                + a.getAppointmentId()
                                + " | Doctor: "
                                + a.getDoctor().getName()
                                + " | Date: "
                                + a.getDate()
                                + " | Time: "
                                + a.getTime()));
    }
}
