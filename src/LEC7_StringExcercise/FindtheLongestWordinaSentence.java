package LEC7_StringExcercise;
import java.util.Scanner;
public class FindtheLongestWordinaSentence {
    public static void main(String args[]) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Input: ");
        String in = scanner.nextLine();
        String[] word=in.trim().split("\\s+");
        String a=word[0];
        int i=1;
        while (i<word.length) {
            if (word[i].length()>a.length()) {
                a=word[i];
            }
            i++; 
        }
        System.out.println("Output: " + a); 
    }
}
