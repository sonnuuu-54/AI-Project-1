import java.util.Scanner;

/**
 * Write a description of class question4 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class question4
{
 public static void main(String[]arg)
 {
     Scanner sc=new Scanner(System.in);
     System.out.println("Enter the StudentName");
     String StudentName=sc.nextLine();
     System.out.println("Enter the Age");
     int Age=sc.nextInt();
     System.out.println("Enter the GPA");
     double GPA=sc.nextInt();
     System.out.println("My name is "+StudentName);
     System.out.println("age "+Age);
     System.out.println("with gpa "+GPA);
 }
}