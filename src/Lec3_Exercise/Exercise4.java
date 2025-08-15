package Lec3_Exercise;
import java.util.Scanner;
public class Exercise4 {
    public static void main(String args[]) {
        Scanner scanner = new Scanner (System.in);
        
        System.out.print("Enter the first float: ");
        double num1 = scanner.nextDouble();
        
        System.out.print("Enter the second float: ");
        double num2 = scanner.nextDouble();
        
        double average = (num1+num2)/2;
        System.out.println("The averages of " + num1 + " and " + num2 + " : " + average);
     }
}
