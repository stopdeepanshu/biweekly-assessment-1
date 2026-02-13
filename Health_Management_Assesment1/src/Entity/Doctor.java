package Entity;

public class Doctor extends User {

    private String specialization;
    private int experience;

    public Doctor(String id, String name, String email,
                  String specialization, int experience) {
        super(id, name, email);
        this.specialization = specialization;
        this.experience = experience;
    }

    public String getSpecialization() { return specialization; }
    public int getExperience() { return experience; }

    @Override
    public void displayDashboard() {
        System.out.println("Doctor Dashboard");
    }
}
