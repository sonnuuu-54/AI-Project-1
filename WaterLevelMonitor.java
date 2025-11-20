
/**
 * Write a description of class WaterLevelMonitor here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class WaterLevelMonitor
{
   public static void main(String[]args)
   {
    int waterlevel = 950;
    System.out.println("Current Water Level :"+waterlevel+"L");
    String message=(waterlevel>=1000)? "warning: water level is 1000L or more":"status: Normal";
    System.out.println(message);
}
    
}