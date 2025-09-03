package LEC7_StringExcercise;
import java.util.Scanner;
public class CapitalizeaProperName {
    public static void main(String args[]) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter full name: ");
        String fn = scanner.nextLine();
        //bỏ khoang trắng đầu, cuối
        fn=fn.trim();
        //Tách các từ ra 
        String[] word = fn.split("\\s+");
        //dùng for-each
        String result = "";
        for (String w: word) {
            String CapitalizeaProperName = w.substring(0,1).toUpperCase()+w.substring(1).toLowerCase();
            result+=CapitalizeaProperName + " ";
        }
        result=result.trim();
        System.out.println("=> " + result);
    }
}
