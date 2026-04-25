import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        
        int evenSum = 0;
        int oddSum = 0;
        int evenCount = 0;
        int oddCount = 0;

        while (n > 0) {
            int digit = n % 10;
            if (digit % 2 == 0) {
                evenCount++;
                evenSum = evenSum + digit;
            } else {
                oddCount++;
                oddSum = oddSum + digit;
            }
            n = n / 10;
        }

        System.out.println(evenSum);
        System.out.println(oddSum);
        System.out.println(evenCount);
        System.out.println(oddCount);
    
    }
}
