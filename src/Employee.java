public class Employee {
    /*
    * STUDENT NAME : HARUNA MOHAMMED
    * STUDENT ID : 22440040
    * Q3            : POLYMORPHISM
    * */
    private final String name;
    private final String staffId;
    private final double monthlySalary;

    public Employee(String name, String staffId, double monthlySalary) {
        this.name = name;
        this.staffId = staffId;
        this.monthlySalary = monthlySalary;
    }

    public String getName() {
        return name;
    }

    public String getStaffId() {
        return staffId;
    }

    public double calculatePay() {
        return monthlySalary;
    }

    public String getRole() {
        return "Salaried";
    }

    @Override
    public String toString() {
        return String.format("Staff ID: %s, Name: %s, Role: %s, Pay: GHS %.2f",
                getStaffId(), getName(), getRole(), calculatePay());
    }
}
