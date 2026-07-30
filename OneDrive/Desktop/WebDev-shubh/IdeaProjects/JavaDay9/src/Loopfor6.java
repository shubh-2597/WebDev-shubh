public class Loopfor6{
    public static void main(String[] args) {
        int n=6;
        int prod=1;
        for(int i=1; i<=n; i++){
            prod = prod*i;
        }
        System.out.println("Factorial of " + n + " = " + prod);
    }
}
// factorial is product of n natural numbers