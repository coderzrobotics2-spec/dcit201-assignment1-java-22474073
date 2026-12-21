// Name: Sachey Valikem Selorm, Student ID: 22474073, Question 3

public class Payroll {

    public static double totalPayroll(Employee[] staff) {
        double total = 0;

        for (Employee e : staff) {
            total += e.calculatePay();
        }

        return total;
    }

    public static double calculateBonus(Employee e) {
        return e.calculatePay() * 0.10;
    }

    public static double calculateBonus(Employee e, double percent) {
        return e.calculatePay() * (percent / 100);
    }

    public static String describe(Employee e) {
        if (e instanceof HourlyEmployee h) {
            return e.getName() + " works " + h.getHoursWorked() + " hours.";
        } else if (e instanceof CommissionEmployee c) {
            return e.getName() + " has made sales of GHS " + c.getSalesTotal() + ".";
        } else {
            return e.getName() + " is on a fixed amount.";
        }
    }
}