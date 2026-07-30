public class Nestedif {
    public static void main(String[] args) {
        int a = 100, b = 20 , c = 3 ;
        if (a>b) {
            if (a > c){
                System.out.println("Maximum " + a); }
        }
        else if (b>c) {
            if (b > a) {
                System.out.println("Maximum " + b);
            }
        }
        else {
            System.out.println("Maximum " + c);
        }

    }
}