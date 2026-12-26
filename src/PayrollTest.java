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
