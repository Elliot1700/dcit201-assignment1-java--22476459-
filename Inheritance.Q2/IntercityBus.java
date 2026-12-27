// Placeholder Vehicle class to resolve type error
class Vehicle {
    private String registrationNumber;
    private int capacity;
    private double baseFare;

    public Vehicle(String registrationNumber, int capacity, double baseFare) {
        this.registrationNumber = registrationNumber;
        this.capacity = capacity;
        this.baseFare = baseFare;
    }

    public String getDetails() {
        return "Registration: " + registrationNumber +
               " | Capacity: " + capacity +
               " | Base Fare: " + baseFare;
    }
}

public class IntercityBus extends Vehicle {
    
    private String Company;

    // Constructor
    public IntercityBus(String registrationNumber, int capacity,
         double baseFare, String company) {

        super(registrationNumber, capacity, baseFare);
        this.Company = company;
    }
    //Getter for Company
    public String getCompany() {
        return Company;
    }   

    // Override getdetails
    @Override
    public String getDetails() {
        return super.getDetails() +
               " | Company: " + Company;
    }
}
