public class VehicleTest {

    public static void main(String[] args) {

        // Create one object of each vehicle type

        Vehicle[] vehicles = {

            new Trotro("GR-1234-24", 15, 10.00,
              "Accra - Madina"),

            new Taxi("GR-5678-24", 15.00, true),

            new IntercityBus("GT-1111-24", 45, 30.00,
                "STC"),

            new VipBus("GT-2222-24", 30, 40.00,
              "VIP Jeoun", true)
        };

        // Loop through the array
        for (Vehicle vehicle : vehicles) {

            System.out.println(vehicle.getDetails());

            System.out.println(
                "Fare for 20 km: GH₵" +
                vehicle.calculateFare(20)
            );

            System.out.println("------------------------");
        }
    }
}
