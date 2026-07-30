package operators.p1;
import java.util.Scanner;
public class Op2 {
    public static void main (String[] args) {
        Scanner sc = new Scanner(System.in);

        // Read input values
        int p = sc.nextInt(); // Principal amount
        double r = sc.nextDouble();      // Annual interest rate (in decimal)
        int t = sc.nextInt();            // Time in years
        int n = sc.nextInt();       // Number of times interest is compounded per year

        // Calculate the compound interest
        double amount = p * Math.pow(1 + (r/ n), n * t);
        double compoundInterest = amount - p;

        // Print the result
        System.out.printf(String.valueOf(compoundInterest));

    }
}
