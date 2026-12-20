
// Name: Sachey Valikem Selorm, Student ID: 22474073, Question 3

public class CommissionEmployee extends Employee {
    private double salesTotal;
    private double commissionRate;

    public CommissionEmployee(String staffId, String name, double baseSalary,
                              double salesTotal, double commissionRate) {
        super(staffId, name, baseSalary);
        this.salesTotal = salesTotal;
        this.commissionRate = commissionRate;
    }

    public double getSalesTotal() {
        return salesTotal;
    }

    @Override
    public double calculatePay() {
        return super.calculatePay() + (salesTotal * commissionRate);
    }

    @Override
    public String getRole() {
        return "Commission";
    }
}
