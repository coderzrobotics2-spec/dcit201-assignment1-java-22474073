
// Name: Sachey Valikem Selorm, Student ID: 22474073, Question 3

public class HourlyEmployee extends Employee {
    private double hourlyRate;
    private double hoursWorked;

    public HourlyEmployee(String staffId, String name, double hourlyRate, double hoursWorked) {
        super(staffId, name, 0);
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    public double getHoursWorked() {
        return hoursWorked;
    }

    @Override
    public String getRole() {
        return "Hourly";
    }

    @Override
    public double calculatePay() {
        if (hoursWorked <= 160) {
            return hourlyRate * hoursWorked;
        }

        double extraHours = hoursWorked - 160;

        return (hourlyRate * 160) + (extraHours * hourlyRate * 1.5);
    }
}
