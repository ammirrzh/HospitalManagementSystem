public class Doctor extends Person {
    private String specialization = "Not assigned";
    private double salary = 0;

    public Doctor() {
        super();
    }

    public Doctor(String name, int age, String specialization, double salary) {
        super(name, age);
        setSpecialization(specialization);
        setSalary(salary);
    }

    public String getSpecialization() { return specialization; }
    public double getSalary() { return salary; }

    public boolean setSpecialization(String specialization) {
        if (specialization == null || specialization.isBlank()) return false;
        this.specialization = specialization;
        return true;
    }

    public boolean setSalary(double salary) {
        if (!Double.isFinite(salary) || salary < 0) return false;
        this.salary = salary;
        return true;
    }

    @Override
    public void displayInfo() {
        System.out.println("[Doctor " + id + "] " + this);
    }

    @Override
    public String toString() {
        return super.toString() + ", Specialization: " + specialization + ", Salary: " + salary;
    }
}