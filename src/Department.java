public class Department {
    private final String name;
    private final Doctor[] doctors;

    public Department(String name, Doctor[] doctors) {
        this.name = name;
        this.doctors = doctors;
    }

    public void displayInfo() {
        System.out.println("Department: " + name);
        for (Doctor d : doctors) {
            System.out.println("  " + d);
        }
    }
}