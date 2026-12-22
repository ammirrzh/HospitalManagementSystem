public class Appointment {
    private final Patient patient;
    private final Doctor doctor;
    private final AppointmentDetails details;

    public Appointment(Patient patient, Doctor doctor, String date, String time, String room) {
        this.patient = patient;
        this.doctor = doctor;
        this.details = new AppointmentDetails(date, time, room); // composition
    }

    public void displayInfo() {
        // shortInfo() is package-private: Appointment can call it, same package
        System.out.println("Appointment: " + patient.shortInfo() + " -> " + doctor.shortInfo());
        System.out.println("  " + patient);
        System.out.println("  " + doctor);
        System.out.println("  " + details);
    }
}