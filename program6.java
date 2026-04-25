import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner ch= new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = ch.nextInt();

        if(num % 2 == 0) {
            System.out.println(num + " is even.");
        } else {
            System.out.println(num + " is odd.");
        }
    }
}