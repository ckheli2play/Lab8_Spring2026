import java.util.Scanner;
/**
 * This is the driver for the RoomSize and CarpetCost classes.
 * It directs the programs to create a room based on user input,
 * and prints out the room's information and cost of carpet for the room.
 *
 * @author Christian King, cking@student.sdccd.edu
 * @version V1.1, 04.29.2026
 * @since 04.24.2026
 */
public class CarpetCostDemo
{       
    public static void main(String[] args){        
        //Initialize variables-----
        boolean moreRooms = true;//flag to control while loop
        String userResponse;
        String objName;
        double objLength;
        double objWidth;
        double objCost;
        
        Scanner keyBoard = new Scanner(System.in);//Create scanner object.
        
        while(moreRooms){
            System.out.print("Enter room Name: ");
            objName = keyBoard.nextLine();
            
            System.out.print("Enter room length: ");
            objLength = keyBoard.nextDouble();
            
            System.out.print("Enter room width: ");
            objWidth = keyBoard.nextDouble();
            
            System.out.print("Enter cost per square foot: ");
            objCost = keyBoard.nextDouble();            
            
            keyBoard.nextLine();//Clear buffer.
            
            RoomSize temp = new RoomSize(objName, objLength, objWidth);
            
            CarpetCost cost = new CarpetCost(temp, objCost);//Creates CarpetCost object with RoomSize object as an argument.           
            
            System.out.println();//White space between input and output.
            //System.out.println(temp);
            System.out.println(cost);
            
            System.out.print("Do you have another room? Enter yes or no: ");
            userResponse = keyBoard.nextLine().toLowerCase();
            System.out.println();//White space
            
            if(userResponse.equals("no"))
                moreRooms = false;
        }        
    }
    
    
}