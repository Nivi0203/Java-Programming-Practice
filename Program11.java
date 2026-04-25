import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        
        int rev = 0;
        int temp = n; 

        while (temp > 0) {
            int digit = temp % 10;
            rev = rev * 10 + digit;
            temp = temp / 10;
        }
        if (rev==n) {
            System.out.println("Palindrome Number");
            
        }
        else{

        System.out.println("Not a Palindrome Number");
    } }
}