
/**
 * The FuelGuage class creates objects
 * to reperesent the volume of fuel in a tank of a vehicle.
 * The units of measurement are in gallons,
 * with 15 gallons as the max volume of tank. 
 *
 * @author Christian King, cking@student.sdccd.edu
 * @version V1.0, 05.01.2026
 * @since 05.01.2026
 */
public class FuelGuage
{    
    //fields
    private String name;//Represents the name of the object.
    private final int MAX_FUEL = 15;//Contant volume of the fuel tank.
    private int galFuel;//Represents the current volume of fuel in the tank.
    
    //methods
    //Constructor
    /**
     * Constructor to make an original FuelGuage object.
     * @param inName is type String for the name of the object.
     * @param inFuel is type int for the amount of fuel in gallons.
     */
    public FuelGuage(String inName, int inFuel){
        name = inName;       
        
        if(inFuel <= 0){//If the input for fuel is negative, then galFuel is set to zero.
            galFuel = 0;
        }        
        else if(inFuel > MAX_FUEL){//if the input for fuel is above the max, then galFuel is set to the max.
            galFuel = MAX_FUEL;        
        }
        else//otherwise the input for fuel is accepted and assigned to galFuel.
            galFuel = inFuel;
    }
    
    /**
     * Constructor that creates an identical object of an object of the same class.
     * @param object2 is type FuelGuage object to be copied by the constructor
     * to make a new FuelGuage object.
     */
    public FuelGuage(FuelGuage object2){
        name = object2.name;
        galFuel = object2.galFuel;
    }
    
    /**
     * Accessor method that returns the name of the object.
     * @return is type String that is the name of the object.
     */
    public String getName(){
        return name;
    }
    
    /**
     * Accessor method that returns the volume of fuel in the tank.
     * @return is type int that represents the volume of fuel in the tank.
     */
    public int getFuel(){
        return galFuel;
    }
    
    /**
     * Accessor method that rerturns the max volume of the tank in gallons.
     * @return is int type that represents the volume of the tank in gallons.
     */
    public int getMaxFuel(){
        return MAX_FUEL;
    }
    
    /**
     * Mutator method that increases the amount of fuel by one gallon increments.
     * It sets the fuel volume to one gallon more than the current amount 
     * of fuel in the tank if the volume of fuel is less than the max volume of the tank.
     */
    public void incrementFuel(){
        int updateFuel = galFuel + 1;
        if(updateFuel <= MAX_FUEL)//galFuel cannot be more than MAx_FUEL.
            galFuel = updateFuel;
        else
            galFuel = MAX_FUEL;        
    }
    
    /**
     * Mutator method that decreases the amount of fuel from from the tank
     * by one gallon increments. It ses the fuel volume to one less of the current
     * volume in the tank if the volume of fuel greater than zero.
     */
    
    public void decrementFuel(){          
        int updateFuel = galFuel - 1;
        if(updateFuel < 0)//galFuel cannot be less than zero
            galFuel = 0;
        else
            galFuel = updateFuel;
    }
    
    /**
     * Method that uses the incrementFuel() method to increase the volume of the fuel
     * in the tank until the volume of fuel is equal to the max volume of the tank.
     */
    public void fillUpTank(){
            while(getFuel() < MAX_FUEL){
                incrementFuel();                            
            }
        }
    
    /**
     * The toString method stores the important information of the object to be easily displayed.
     * This includes the name, current gallons of fuel, and the max volume of the fuel tank.
     */
    public String toString(){
        String str = "Car name: " + name +
                "\nGallons of fuel: " + galFuel +
                "\nTank size: " + MAX_FUEL;
        return str;
    } 
    
    
    
    
   
}