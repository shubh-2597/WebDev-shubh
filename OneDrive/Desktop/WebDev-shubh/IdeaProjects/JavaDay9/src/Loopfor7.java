public class Loopfor7 {
    public static void main(String[] args) {
        int n=100;
        int fact = 1;
        for(int i=1; i<=n; i++){
            fact = n%i;
           if (fact==0) {
               if (i != n)
               System.out.print(i + ", ");
               else System.out.println(i);
           }

        }

    }
}
// Factors