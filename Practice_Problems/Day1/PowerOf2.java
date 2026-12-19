import java.util.Scanner;

public class PowerOf2 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Please enter a value where 0 <= N < 31: ");
        int n = scan.nextInt();

        if (n < 0 || n >= 31) {
            System.out.println("Invalid input! Please enter a value where 0 <= N < 31.");
            return;
        }

        int powerOfTwo = 1;


        for (int i = 0; i <= n; i++) {
            System.out.println("2^" + i + " = " + powerOfTwo);
            powerOfTwo = powerOfTwo * 2; 
        }
    }
}
