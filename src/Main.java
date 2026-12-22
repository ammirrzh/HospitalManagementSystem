import java.util.Locale;
import java.util.Scanner;

public class Main {
    static Scanner in = new Scanner(System.in);

    public static void main(String[] args) {
        Patient p1 = new Patient("Aruzhan Saparova", 19, "Flu", 5000);
        Patient p2 = new Patient("Daniyar Omarov", 34, "Migraine", 1200);
        Patient p3 = new Patient();
        Patient[] patients = {p1, p2, p3};

        Doctor d1 = new Doctor("Aigerim Bekova", 41, "Therapist", 450000);
        Doctor d2 = new Doctor("Timur Akhmetov", 50, "Neurologist", 600000);
        Doctor d3 = new Doctor();
        Doctor[] doctors = {d1, d2, d3};

        Department[] departments = {
                new Department("General Medicine", new Doctor[]{d1, d3}),
                new Department("Neurology", new Doctor[]{d2})
        };

        Appointment[] appointments = {
                new Appointment(p1, d1, "2026-12-23", "09:00", "101"),
                new Appointment(p2, d2, "2026-12-23", "10:30", "205"),
                new Appointment(p3, d3, "2026-12-24", "11:00", "102")
        };

        System.out.println("--- Before changing specialization ---");
        appointments[0].displayInfo();
        d1.setSpecialization("Surgeon");
        System.out.println("--- After changing specialization ---");
        appointments[0].displayInfo();

        System.out.println("\n--- All people ---");
        Person[] people = {p1, p2, p3, d1, d2, d3};
        for (Person person : people) {
            person.displayInfo();
        }

        while (true) {
            System.out.println("\n1 Patients  2 Doctors  3 Departments  4 Appointments  5 Find person");
            System.out.println("6 Add charge  7 Pay bill  8 Update specialization  0 Exit");
            int choice = readInt("Choice: ");

            switch (choice) {
                case 1 -> { for (Patient p : patients) p.displayInfo(); }
                case 2 -> { for (Doctor d : doctors) d.displayInfo(); }
                case 3 -> { for (Department d : departments) d.displayInfo(); }
                case 4 -> { for (Appointment a : appointments) a.displayInfo(); }
                case 5 -> {
                    Person found = find(people, readInt("ID: "));
                    if (found == null) System.out.println("Error: person not found");
                    else found.displayInfo();
                }
                case 6, 7 -> {
                    if (find(patients, readInt("Patient ID: ")) instanceof Patient p) {
                        double amount = readDouble("Amount: ");
                        boolean ok = (choice == 6) ? p.addCharge(amount) : p.payBill(amount);
                        System.out.println(ok ? "Success. Balance: " + p.getOutstandingBalance()
                                : "Error: operation rejected");
                    } else {
                        System.out.println("Error: patient not found");
                    }
                }
                case 8 -> {
                    if (find(doctors, readInt("Doctor ID: ")) instanceof Doctor d) {
                        System.out.print("New specialization: ");
                        boolean ok = d.setSpecialization(in.nextLine());
                        System.out.println(ok ? "Success" : "Error: cannot be blank");
                    } else {
                        System.out.println("Error: doctor not found");
                    }
                }
                case 0 -> {
                    System.out.println("Goodbye!");
                    return;
                }
                default -> System.out.println("Error: invalid input");
            }
        }
    }

    static Person find(Person[] list, int id) {
        for (Person p : list) {
            if (p.getId() == id) return p;
        }
        return null;
    }

    static int readInt(String prompt) {
        System.out.print(prompt);
        Scanner line = new Scanner(in.nextLine());
        return line.hasNextInt() ? line.nextInt() : -1;
    }

    static double readDouble(String prompt) {
        System.out.print(prompt);
        Scanner line = new Scanner(in.nextLine()).useLocale(Locale.US);
        return line.hasNextDouble() ? line.nextDouble() : -1;
    }
}