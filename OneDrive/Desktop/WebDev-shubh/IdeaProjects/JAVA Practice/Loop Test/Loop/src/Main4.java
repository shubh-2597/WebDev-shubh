public class Main4 {
    public static void main(String[] args) {
        char ch = '*';
        int a =6;
        for(int i=0; i<=5; i++) {
            for(int j =0; j<=a-i; j++) {
                System.out.print(" ");
            }
            for(int x=1; x<=(2*i + 1); x++) {
                System.out.print(ch);
            }
            System.out.println();
        }
        for(int i=5; i>=0; i--) {
            for(int j=0; j<=a-i; j++){
                System.out.print(" ");
            }
            for(int x=1; x<=(2*i + 1); x++) {
                System.out.print(ch);
            }
            System.out.println();
        }
    }
}