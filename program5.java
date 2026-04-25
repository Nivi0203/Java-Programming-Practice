
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = 10;
        int b = 20;
        int c = 30;


        if (a >= b && a >= c) {
            System.out.println("10 is the largest number");
        } else if (b >= a && b >= c) {
            System.out.println("20 is the largest number");
        } else {
            System.out.println("30 is the largest number");
        }
    }
}