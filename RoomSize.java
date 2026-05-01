
/**
 * The RoomSize class creates objects with a name and dimensions of length and width.
 * It has an accessor method for the area,
 * and a toString method to dispaly the room information.
 *
 * @author Christian King, cking@student.sdccd.edu
 * @version V1.1, 04.29.2026
 * @since 04.23.2026
 */
public class RoomSize
{
    //Version notes:
     //Removed main().
     
    //Fields-----
    private String name;
    private double length;
    private double width;    
    
    //Methods-----
    /**
     * Normal constructor that assigns all the fields of the object to the arguments.
     * @param inName is string type for the room name.
     * @param inLen is a double type for the length dimension of the room.
     * @param inWidth is a double type for the width dimension of the room.
     */
    public RoomSize(String inName, double inLen, double inWidth){
        name = inName;
        length = inLen;
        width = inWidth;        
    }
    
    /**
     * Copy constructor that creates an identical RoomSize object of another object in the same class.
     * @param object2 the RoomSize class object to be copied.
     */
    public RoomSize(RoomSize object2){
        name = object2.name;
        length = object2.length;
        width = object2.width;        
    }
    
    /**
     * Getter/Accessor that returns the area of a room.
     * @return is the area of the room.
     */
    public double getArea(){
        return length * width;        
    }
    
    /**
     * Method that prints out the name, length, width, and area information of the room.
     * The string is expressed by using a print(object), 
     * the print method with the object as the argument.
     * @return String of the room information.
     */
    public String toString(){
        String str = "Room Name: " + name +
                "\nLength: " + length +
                "\nWidth: " + width +
                "\nArea: " + getArea();
        return str;
    }        
    
}