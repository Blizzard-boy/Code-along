/**
 * Tracks state for a vehicle.
 * @author Jacob K.
 * @version 1.0
 * @since September 2025
 */

public class Vehicle {  
        // Make 
    private String make;

        // Model
    private String model;

        // Year
    private int year;

        // Fuel Efficiency
    private double efficiency; // miles per gallon

        // Fuel Capacity
    private  double capacity;

        // Current Fuel
    private double currentFuel;

        // Total Mileage
    private double mileage;

    //Constructor
    /**
     * @param mk make
     * @param md modle
     * @param yr year
     * @param eff fuel efficency 
     * @param cap fuel capacity 
     * @param ful current fuel
     * @param mls milage
     */
    public Vehicle(String mk, String md, int yr, double eff, double cap,
                    double ful, double mls) {

        make = mk;
        model = md;
        year = yr;
        efficiency = eff;
        capacity = cap;
        currentFuel = ful;
        mileage = mls;
    }
    //Getters
    public String getMake() {return make;}
    public String getModel() {return model;}
    public int getYear() {return year;}
    public double getMileage() {return mileage;}
    public double getCurrentFuel() {return currentFuel;}
    public double getCapacity() {return capacity;}
    public double getEfficiency() {return efficiency;}

    //Setters and or Mutator 
    /**
     * Drives a vechicle a certain number of miles
     * 
     * @param miles numbers of miles attempted to drive
     * @return numbers of miles actually driven
     */
    public double drive(double miles) {

        double fuelNeeded = miles / efficiency;
        double milesTravled;
        if (fuelNeeded > currentFuel) {
            milesTravled = currentFuel*efficiency;
            currentFuel = 0.0;
        }
        else {
            milesTravled = miles;
            currentFuel -= fuelNeeded;
        }
        mileage += milesTravled;
        return milesTravled;
    }
}
