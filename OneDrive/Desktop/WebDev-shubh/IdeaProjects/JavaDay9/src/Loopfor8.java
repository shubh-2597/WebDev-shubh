public class Loopfor8 {
    public static void main(String[] args) {
        int n= 19;
        int c =0;
        for (int i=1; i<=n; i++) {
            if (n % i == 0) c++;
        }
            if (c == 2) System.out.println(n + " is a prime number.");
            else System.out.println(n + " is a not prime number.");


    }
}
// Check weather n is a Prime Number or not.