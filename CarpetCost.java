
/**
 * The objects of the class are created from aggregation with the RoomSize class.
 * It uses a RoomSize object and the a double type number for the cost per square foot
 * to calculate the total cost of carpet for a room.
 *
 * @author Christian King, cking@student.sdccd.edu
 * @version V1.1, 04.29.2026
 * @since 04.24.2026
 */
public class CarpetCost
{
    //Version notes.
     //Removed main().
     //Added size+ in toString().
     
    //Fields-----
    private RoomSize size;//Holds the new object created in the CarpetCost() constructor.
    private double costPerSqFt;
    
    //Methods-----
    /**
     * Constructor for CarpetCost object with RoomSize and double types as parameters.
     * The method uses the RoomSize copy constructor to create a copy to utilize instead
     * of the original RoomSize object.
     * @param area is a RoomSize type object for the method to copy.
     * @param cost is a double type number to assign to the costPerSqFt field of the object.
     */
    public CarpetCost(RoomSize area, double cost){
        // creates another object identical to the object passed to the area parameter.
        size = new RoomSize(area);
        costPerSqFt = cost;
    }
    
    /**
     * Accessor method to calculate and return the total cost of the carpet
     * based on the costPerSqFt and area of the carpet.
     * @return is the total price of the carpet.
     */
    public double getCost(){
        return size.getArea() * costPerSqFt;
    }
    
    /**
     * toString method that returns a formated string with the cost per square foot
     * and the total price of the carpet.
     * @return is the string of information for the cost of the carpet.
     */
    public String toString(){        
        String str = String.format(size+
                    "\nThe cost per sq ft is: $%,.2f\n"+
                    "The total cost is: $%,.2f\n", costPerSqFt, getCost());
                
        return str;
    }
}