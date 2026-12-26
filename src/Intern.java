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
