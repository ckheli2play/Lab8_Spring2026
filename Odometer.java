
/**
 * The Odometer class creates objects that track the miles of the vehicle.
 * It utilizes the FuelGuage class object to determine
 * the fuel depleted by the miles driven.
 *
 * @author Christian King, cking@student.sdccd.edu
 * @version V1.0, 05.01.2026
 * @since 05.01.2026
 */
public class Odometer
{    
    //fields
    private FuelGuage guage;//Variable of type FuelGuage.
    private int mileage;
    private int milesSinceAddingFuel;
    private final int milesPerGal = 24;
    
    //methods
    /**
     * Constructor method that takes a type FuelGuage argument and the FuelGuage copy constructor
     * to set the guage field. It takes a type int argument to set the mileage, 
     * and sets the milesSinceAddingFuel to zero.
     * 
     * @param temp is type FuelGuage which is copied into the guage field.
     * @param inMiles is type int to assign the mileage of the vehicle. 
     */
    public Odometer(FuelGuage temp, int inMiles){
        guage = new FuelGuage(temp);
        mileage = inMiles;
        milesSinceAddingFuel = 0;
    }
    
    /**
     * Mutator method to increase the mileage by one mile increments,
     * as long as the mileage is less than one million miles.
     * If it reaches one million miles, then the mileage reset to 0.
     */
    public void incrementMiles(){
        int updateMiles = mileage + 1;
        if(updateMiles >= 1000000)
            mileage = 0;
        else
            mileage = updateMiles;
            
        incrementMilesSinceAddingFuel();        
    }
    
    /**
     * Accessor method that returns the value in the guage variable.
     * @return is the value in the guage variable.
     */
    public FuelGuage getGuage(){
        return guage;
    }
    
    /**
     * Mutator method to set mileage.
     * @param inMiles is int type to assign to the mileage.
     */
    public void setMiles(int inMiles){
        mileage = inMiles;
    }
        
    /**
     * Accessor method that returns the value in the mileage variable.
     * @return the value in the mileage variable.
     */  
    public int getMiles(){
        return mileage;
    }
    
    /**
     * Accessor method that returns the value in the milesPerGal constant.
     * @return the value in the milesPerGal constant.
     */
    public int getMilesPerGal(){
        return milesPerGal;
    }
    
    /**
     * Mutator method that increases the milesSinceAddingFuel value by one mile increments.
     */
    public void incrementMilesSinceAddingFuel(){               
        milesSinceAddingFuel += 1;        
    }
    
    /**
     * Mutator method that resets the milesSinceAddingFuel value to 0.
     */
    public void resetMilesSinceAddingFuel(){
        milesSinceAddingFuel = 0;
    }    
    
    /**
     * Accessor method that returns the milesSinceAddingFuel value.
     */
    public int getMilesSinceAddingFuel(){
        return milesSinceAddingFuel;
    }
    
    /**
     * The toString method stores the important information of the object to be easily displayed.
     * This includes the mileage, miles since adding some fuel, 
     * and the miles per gallon efficiency rate of the vehicle.
     */
    public String toString(){
        String str = guage +
                "\nMileage is: " + mileage +
                "\nMiles since fueling is: " + milesSinceAddingFuel +
                "\nMilesperGal is: " + milesPerGal;
                
        return str;
    }
}