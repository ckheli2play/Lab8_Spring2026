
/**
 * OdometerDemo is the driver that utilizes the Odometer and FuelGuage classes
 * to demonstrate how the miles driven has an effect on the fuel guage of a vehicle.
 * It creates Odometer and FuelGuage objects and combines their methods in a squence 
 * which decreases the volume of fuel in a tank based on distance the vehicle has driven.
 *
 * @author Christian King, cking@student.sdccd.edu
 * @version V1.0, 05.01.2026
 * @since V1.0, 05.01.2026
 */
public class OdometerDemo
{    
    public static void main(String[] args){
        //Create 1st FuelGuage and Odometer objects that correlate with each other.
        FuelGuage guage1 = new FuelGuage("car1", 6);
        Odometer odom1 = new Odometer(guage1, 1000);        
                
        displayStatus(odom1);//Call displayStatus() method.
        
        driveVehicle(odom1);//Call driveVehicle() method.        
        
        //Create 2nd FuelGuage and Odometer objects that correlate with each other.
        FuelGuage guage2 = new FuelGuage("car2", 8);
        Odometer odom2 = new Odometer(guage2, 999850);
        
        displayStatus(odom2);//Call displayStatus() method.
        
        driveVehicle(odom2);//Call driveVehicle() method.
           
    }
    
    /**
     * Method that prints and displays the Initial status of the vehicles odometer
     * and fuel tank before the vehicle is driven.
     * 
     * @param inMeter is type Odometer is used to access and display
     * the information associated with the odometer and the fuel guage.
     */
    public static void displayStatus(Odometer inMeter){
        //Display the gas level in the fuel tank.
        System.out.println(inMeter.getGuage().getName() + " gas level: " +
                            inMeter.getGuage().getFuel() + "\n"); 
                            
        //Fill up the tank with the fillUpTank() method.
        inMeter.getGuage().fillUpTank();        
        inMeter.resetMilesSinceAddingFuel();//Reset the variable for miles since adding fuel to zero.
        
        //Display the fuel tank of the car is filling up.
        System.out.println(inMeter.getGuage().getName() + " is filling up\n");
        
        //Display the gas level in the fuel tank is at the max gas level.        
        System.out.println(inMeter.getGuage().getName() + " gas level: " +
                            inMeter.getGuage().getFuel() + "\n");
                            
        //Display the car is off and not running.                   
        System.out.println(inMeter.getGuage().getName() + " is off\n");
    }
    
    
    /**
     * Method that simulates driving a vehicle by displaying the relationship between
     * the miles driven and the fuel in the fuel tank.
     *  
     * @param inMeter is type Odometer which has access to public methods
     * of Odometer and FuelGuage classes. 
     */
    public static void driveVehicle(Odometer inMeter){
        //Display horizontal line to separate the data displayed in the driveVehicle() method.
        System.out.println("-----------------------------------"); 
        
        inMeter.resetMilesSinceAddingFuel();//set milesSinceAddingFuel to zero.
        
        //While loop increments the miles driven, and also decrements the fuel amount based on the miles driven.
        //and ends when the fuel amount is zero.
        while(inMeter.getGuage().getFuel() > 0){
            inMeter.incrementMiles();            
            //Condition that decrements the fuel every 24 miles. Which is the constant milesPerGal.
            if(inMeter.getMilesSinceAddingFuel() % inMeter.getMilesPerGal() == 0){
                inMeter.getGuage().decrementFuel();                
            }
            System.out.printf("Mileage: %6d, Fuel(Gal Left): %2d\n", inMeter.getMiles(), inMeter.getGuage().getFuel());        
        }
        System.out.println("Out of gas!");
        System.out.println();//White space for next data group.
        
    }
}