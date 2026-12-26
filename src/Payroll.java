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
