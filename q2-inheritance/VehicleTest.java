// Name: Sachey Valikem Selorm, Student ID: 22474073, Question 2

public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] vehicles = {
                new Trotro("GR-1234-24", 15, 2.0, "Madina - Circle"),
                new Taxi("GR-5678-24", 5.0, true),

                new IntercityBus("GR-9012-24", 50, 20.0, "VIP Jeoun"),

                new VipBus("GR-3456-24", 40, 20.0, "STC", true)
        };

        for (Vehicle v : vehicles) {
            System.out.println(v.getDetails());
            System.out.printf("Fare for 20 km: GHS %.2f%n", v.calculateFare(20));
            System.out.println();
        }
    }
}