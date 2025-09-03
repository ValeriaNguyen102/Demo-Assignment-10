package LEC7_StringExcercise;
import java.util.Scanner;
public class ReversetheWordsinaSentence {
    public static void main (String args[]) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a sentence: ");
        String se = scanner.nextLine();
        String[] word = se.split(" "); 
        System.out.print("Enter Index1: ");
        int index1 = scanner.nextInt();
        System.out.print("Enter Index2: ");
        int index2 = scanner.nextInt();
        String temp = word[index1];
        word[index1]=word[index2];
        word[index2]=temp;
        StringBuilder sb = new StringBuilder();
        for (int i=0;i<word.length; i++) {
            sb.append(word[i]);
            if (i!=word.length-1) {
                sb.append(" ");
            }
            
        }
        System.out.println("Sentence after swapping words: " + sb.toString());
    }
}
