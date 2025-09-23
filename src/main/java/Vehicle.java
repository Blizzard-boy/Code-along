/**
 * Tracks state for a vehicle.
 * @author Jacob K.
 * @version 1.0
 * @since September 2025
 */

public class Vehicle {  
        // Make 
    public String make;

        // Model
    public String model;

        // Year
    public int year;

        // Fuel Efficiency
    public double efficiency; // miles per gallon

        // Fuel Capacity
    public  double capacity;

        // Current Fuel
    public double currentFuel;

        // Total Mileage
    public double mileage;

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

}
