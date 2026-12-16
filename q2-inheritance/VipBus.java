// Name: Sachey Valikem Selorm, Student ID: 22474073, Question 2

public class VipBus extends IntercityBus {
    private boolean hasWifi;

    public VipBus(String registrationNumber, int capacity, double baseFare,
                  String company, boolean hasWifi) {
        super(registrationNumber, capacity, baseFare, company);
        this.hasWifi = hasWifi;
    }

    @Override
    public double calculateFare(double km) {
        return 1.5 * super.calculateFare(km);
    }

    @Override
    public String getDetails() {
        return super.getDetails() + " | Wi-Fi: " + (hasWifi ? "Available" : "Not Available");
    }
}