package LEC7_StringExcercise;
import java.util.Scanner;
public class CountWordsinaString {
    public static void main(String args[]) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Input: ");
        String in = scanner.nextLine();
        in=in.trim();
        if (in.isEmpty()) {
            System.out.println("The number of words in the string is: 0");
            return;
        }
        String[] word=in.trim().split("\\s+");
        int count=word.length;
        System.out.println("The number of words in the string is: " + count);
    }
}
