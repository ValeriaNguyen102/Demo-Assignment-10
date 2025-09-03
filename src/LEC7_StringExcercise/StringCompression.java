package LEC7_StringExcercise;

import java.util.Scanner;

class StringCompression {
    public static void main(String args[]) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Input: ");
        String in = scanner.nextLine();
        String result = ""; 
        int count = 1; 
           for (int i=0;i<in.length();i++) {
            if (i<in.length()-1&&in.charAt(i)==in.charAt(i+1)) {
                count++;
            } else {
                result=result + in.charAt(i) + count;
                count=1; 
            }
        }
        System.out.println("Output: " + result);
    }
}
