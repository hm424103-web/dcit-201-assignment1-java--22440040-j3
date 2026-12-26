STUDENT NAME: HARUNA MOHAMMED
STUDENT ID : 22440040
REPOSITORY LINK :https://github.com/hm424103-web/dcit-201-assignment1-java--22440040-j3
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


public class CommissionEmployee extends Employee {
    private final double salesTotal;
    private final double commissionRate;

    public CommissionEmployee(String name, String staffId, double baseSalary,
                              double salesTotal, double commissionRate) {
        super(name, staffId, baseSalary);
        this.salesTotal = salesTotal;
        this.commissionRate = commissionRate;
    }

    public class HourlyEmployee extends Employee {
    /*
     * STUDENT NAME : HARUNA MOHAMMED
     * STUDENT ID : 22440040
     * Q3            : POLYMORPHISM
     * */
    private final double hourlyRate;
    private final double hoursWorked;

    public HourlyEmployee(String name, String staffId, double hourlyRate, double hoursWorked) {
        super(name, staffId, 0.0);
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    public double getHourlyRate() {
        return hourlyRate;
    }

    public double getHoursWorked() {
        return hoursWorked;
    }

    @Override
    public double calculatePay() {
        double regularHours = Math.min(hoursWorked, 160.0);
        double overtimeHours = Math.max(hoursWorked - 160.0, 0.0);
        return regularHours * hourlyRate + overtimeHours * hourlyRate * 1.5;
    }

    @Override
    public String getRole() {
        return "Hourly";
    }
}

public class Intern extends Employee {
    /*
     * STUDENT NAME : HARUNA MOHAMMED
     * STUDENT ID : 22440040
     * Q3            : POLYMORPHISM
     * */
    public static final double STIPEND = 1200.00;

    public Intern(String name, String staffId) {
        super(name, staffId, STIPEND);
    }

    @Override
    public String getRole() {
        return "Intern";
    }
}


public class Payroll {
    /*
     * STUDENT NAME : HARUNA MOHAMMED
     * STUDENT ID : 22440040
     * Q3            : POLYMORPHISM
     * */
    private Payroll() {
    }

    public static double totalPayroll(Employee[] staff) {
        double total = 0.0;
        for (Employee employee : staff) {
            total += employee.calculatePay();
        }
        return total;
    }

    public static double calculateBonus(Employee employee) {
        return calculateBonus(employee, 10.0);
    }

    public static double calculateBonus(Employee employee, double percent) {
        return employee.calculatePay() * percent / 100.0;
    }

    public static String describe(Employee employee) {
        if (employee instanceof HourlyEmployee hourly) {
            return String.format("%s worked %.2f hours.", hourly.getName(), hourly.getHoursWorked());
        } else if (employee instanceof CommissionEmployee commission) {
            return String.format("%s sold GHS %.2f in sales.",
                    commission.getName(), commission.getSalesTotal());
        } else if (employee instanceof Intern) {
            return String.format("%s is on a fixed stipend of GHS %.2f.",
                    employee.getName(), employee.calculatePay());
        } else {
            return String.format("%s is on a fixed monthly salary of GHS %.2f.",
                    employee.getName(), employee.calculatePay());
        }
    }
}

public class PayrollTest {
    /*
     * STUDENT NAME : HARUNA MOHAMMED
     * STUDENT ID : 22440040
     * Q3            : POLYMORPHISM
     * */
    public static void main(String[] args) {
        Employee[] staff = {
                new Employee("Ama Mensah", "S001", 5000.00),
                new HourlyEmployee("Kojo Owusu", "H002", 25.00, 172.0),
                new CommissionEmployee("Esi Boateng", "C003", 3000.00, 40000.00, 0.05),
                new Intern("Yaw Asante", "I004")
        };

        for (Employee employee : staff) {
            System.out.println(employee);
        }

        System.out.printf("Total payroll: GHS %.2f%n", Payroll.totalPayroll(staff));
        System.out.printf("10%% bonus for %s: GHS %.2f%n",
                staff[0].getName(), Payroll.calculateBonus(staff[0]));
        System.out.printf("15%% bonus for %s: GHS %.2f%n",
                staff[0].getName(), Payroll.calculateBonus(staff[0], 15.0));

        for (Employee employee : staff) {
            System.out.println(Payroll.describe(employee));
        }
    }
}


    public double getSalesTotal() {
        return salesTotal;
    }

    public double getCommissionRate() {
        return commissionRate;
    }

    @Override
    public double calculatePay() {
        return super.calculatePay() + salesTotal * commissionRate;
    }

    @Override
    public String getRole() {
        return "Commission";
    }
}


