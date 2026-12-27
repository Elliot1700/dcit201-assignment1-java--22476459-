public class Trotro extends Vehicle {

    private String route;

    // Constructor
    public Trotro(String registrationNumber, int capacity,
         double baseFare, String route) {

        super(registrationNumber, capacity, baseFare);
        this.route = route;
    }

    // Override calculateFare
    @Override
    public double calculateFare(double km) {
        return baseFare + (0.80 * km);
    }

    // Override getDetails
    @Override
    public String getDetails() {
        return super.getDetails() +
       " | Route: " + route;
    }
}

