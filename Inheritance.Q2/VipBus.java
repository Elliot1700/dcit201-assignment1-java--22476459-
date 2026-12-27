public class VipBus extends IntercityBus {

    private boolean hasWifi;
    private double baseFare;

    // Constructor
    public VipBus(String reg, int capacity,
                  double baseFare, String company,
                  boolean hasWifi) {

        super(reg, capacity, baseFare, company);
        this.baseFare = baseFare;
        this.hasWifi = hasWifi;
    }

    // Override calculateFare
    public double calculateFare(double km) {
        return baseFare * km * 1.5;
    }

    // Override getDetails
    @Override
    public String getDetails() {
        return super.getDetails() +
               " | Wi-Fi: " + hasWifi;
    }
}
    

