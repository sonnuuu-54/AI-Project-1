import java.util.Scanner;

/**
 * Write a description of class question5 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class question5
{
    public static void main(String[]args)
 {
     Scanner sc=new Scanner(System.in);
        System.out.println("Enter the firstNumber");
        int firstNumber=sc.nextInt();
        System.out.println("Enter the secondNumber");
        int secondNumber=sc.nextInt();
        System.out.println("First Number ="+firstNumber);
        System.out.println("Second Number ="+secondNumber);
        int sum=firstNumber+secondNumber;
        System.out.println("Sum of two number is "+sum);   
    }
}