package Lec3_Exercise;
import java.util.Scanner;
public class Exercise2 {
    public static void main ( String args[]) {
        Scanner scanner = new Scanner (System.in);
        
        System.out.print("What's your name? : ");
        String name = scanner.nextLine();
        
        System.out.print("How old are you? : ");
        int old = scanner.nextInt();
        
        System.out.println("Hello " + name + ", you are " + old + " years old.");
    }
}
