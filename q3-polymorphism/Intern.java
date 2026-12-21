
// Name: Sachey Valikem Selorm, Student ID: 22474073, Question 3

public class Intern extends Employee {
    private static final double STIPEND = 1200;

    public Intern(String staffId, String name) {
        super(staffId, name, STIPEND);
    }

    @Override
    public String getRole() {
        return "Intern";
    }

    
}
