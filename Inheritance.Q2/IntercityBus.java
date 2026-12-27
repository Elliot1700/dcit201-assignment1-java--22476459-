public class IntercityBus extends Vehicle {

    private String company;

    // Constructor
    public IntercityBus(String reg, int capacity,
                        double baseFare, String company) {

        super(reg, capacity, baseFare);
        this.company = company;
    }

    // Getter for company
    public String getCompany() {
        return company;
    }

    // Override getDetails
    @Override
    public String getDetails() {
        return super.getDetails() +
               " | Company: " + company;
    }
}
