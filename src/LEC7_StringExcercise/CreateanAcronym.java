package LEC7_StringExcercise;
import java.util.Scanner;
public class CreateanAcronym {
    public static void main(String args[]) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Input: ");
        String in = scanner.nextLine();
        String[] word=in.trim().split("\\s+");
        String viettat="";
        for (String w:word) {
            viettat=viettat + Character.toUpperCase(w.charAt(0));
        }
        System.out.println("Output: " + viettat);
    }
}
