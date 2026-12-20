// Name: Sachey Valikem Selorm, Student ID: 22474073, Question 3

public class Employee {
    private String name;
    private String staffId;
    private double monthlySalary;

    public Employee(String staffId, String name, double monthlySalary) {
        this.staffId = staffId;
        this.name = name;
        this.monthlySalary = monthlySalary;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getStaffId() {
        return staffId;
    }

    public void setStaffId(String staffId) {
        this.staffId = staffId;
    }

    public double calculatePay() {
        return monthlySalary;
    }

    public String getRole() {
        return "Salaried";
    }

    @Override
    public String toString() {
        return String.format("%s | %s | %s | GHS %.2f",
                staffId, name, getRole(), calculatePay());
    }
}
