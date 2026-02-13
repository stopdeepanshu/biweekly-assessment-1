package MainClass;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Scanner;

import Entity.Admin;
import Entity.Doctor;
import Entity.Patient;
import Exception.AppointmentNotFoundException;
import Exception.DateNotPossibleException;
import Exception.DoctorNotAvailableException;
import Exception.InvalidUserException;
import Exception.MedicalRecordNotFoundException;
import Service.HealthcareServices;

public class Driver {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		HealthcareServices service = new HealthcareServices();

		Admin admin = new Admin("admin", "System Admin", "admin@123");

		boolean mainFlag = true;

		while (mainFlag) {

			System.out.println("\n===== DIGITAL HEALTHCARE PLATFORM =====");
			System.out.println("1. Admin Login");
			System.out.println("2. Patient Register");
			System.out.println("3. Patient Login");
			System.out.println("4. Exit");

			int mainChoice = sc.nextInt();
			sc.nextLine();

			try {

				switch (mainChoice) {

				//admin's login
				case 1:

					System.out.print("Admin ID: ");
					String adminId = sc.nextLine();

					System.out.print("Admin Email: ");
					String adminEmail = sc.nextLine();

					if (!admin.getId().equals(adminId) || !admin.getEmail().equals(adminEmail)) {
						System.err.println("Invalid Credentials!");
						break;
					}

					boolean adminFlag = true;

					while (adminFlag) {

						admin.displayDashboard();
						int choice = sc.nextInt();
						sc.nextLine();

						switch (choice) {

						case 1:
							System.out.print("Doctor ID: ");
							String dId = sc.nextLine();

							System.out.print("Name: ");
							String name = sc.nextLine();

							System.out.print("Email: ");
							String dEmail = sc.nextLine();

							System.out.print("Specialization: ");
							String spec = sc.nextLine();

							System.out.print("Experience: ");
							int exp = sc.nextInt();
							sc.nextLine();

							Doctor doctor = new Doctor(dId, name, dEmail, spec, exp);

							admin.addDoctor(service, doctor);
							break;

						case 2:
							System.out.print("Doctor ID to Remove: ");
							String removeId = sc.nextLine();
							admin.removeDoctor(service, removeId);
							break;

						case 3:
							service.viewAllDoctors();
							break;

						case 4:
							adminFlag = false;
							break;

						default:
							System.err.println("Invalid Choice!");
						}
					}
					break;

				//Patient registration
				case 2:

					System.out.print("Patient ID: ");
					String pId = sc.nextLine();

					System.out.print("Name: ");
					String pName = sc.nextLine();

					System.out.print("Email: ");
					String pEmail = sc.nextLine();

					Patient patient = new Patient(pId, pName, pEmail);

					service.registerPatient(patient);
					break;

				// patient login
				case 3:

					System.out.print("For Login Enter valid  Patient ID: ");
					String loginId = sc.nextLine();

					Patient loggedPatient = service.loginPatient(loginId);

					if (loggedPatient == null) {
						System.out.println("Patient not found!");
						break;
					}

					boolean patientFlag = true;

					while (patientFlag) {

						System.out.println("\n===== PATIENT DASHBOARD =====");
						System.out.println("1. Book Appointment");
						System.out.println("2. Cancel Appointment");
						System.out.println("3. View My Appointments");
						System.out.println("4. Logout");

						int pChoice = sc.nextInt();
						sc.nextLine();

						switch (pChoice) {

						case 1:
							System.out.print("Appointment ID: ");
							String appId = sc.nextLine();

							System.out.print("Doctor ID: ");
							String docId = sc.nextLine();

							System.out.print("Date (yyyy-mm-dd): ");
							LocalDate date = LocalDate.parse(sc.nextLine());

							System.out.print("Time (HH:mm): ");
							LocalTime time = LocalTime.parse(sc.nextLine());

							service.bookAppointment(appId, loginId, docId, date, time);
							break;

						case 2:
							System.out.print("Appointment ID: ");
							String cancelId = sc.nextLine();
							service.cancelAppointment(cancelId, loginId);
							break;

						case 3:
							service.viewPatientAppointments(loginId);
							break;

						case 4:
							patientFlag = false;
							break;

						default:
							System.err.println("Invalid Choice!");
						}
					}
					break;

				case 4:
					mainFlag = false;
					break;

				default:
					System.err.println("Invalid Choice!");
				}

			} catch (InvalidUserException e) {
				System.out.println("User Error: " + e.getMessage());
			} catch (DoctorNotAvailableException e) {
				System.out.println("Doctor Error: " + e.getMessage());
			} catch (DateNotPossibleException e) {
				System.out.println("Date Error: " + e.getMessage());
			} catch (AppointmentNotFoundException e) {
				System.out.println("Appointment Error: " + e.getMessage());
			} catch (MedicalRecordNotFoundException e) {
				System.out.println("Medical Record Error: " + e.getMessage());
			} catch (Exception e) {
				System.out.println("General Error: " + e.getMessage());
			}
		}

		System.out.println("System Closed.");
	}
}
