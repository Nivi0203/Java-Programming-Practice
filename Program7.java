import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc= new Scanner (System.in);
        int a= sc.nextInt();
        int b= sc.nextInt();
        int c= sc.nextInt();
        int secondLargest;
        if (a >= b && a >= c) {
            secondLargest = (b > c) ? b : c;
        } else if (b >= a && b >= c) {
            secondLargest = (a > c) ? a : c;
        } else {
            secondLargest = (a > b) ? a : b;
        }

        System.out.println("The second largest number is: " + secondLargest);
    }
}