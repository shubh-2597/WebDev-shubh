public class Main3 {
    public static void main(String[] args) {
        char ch = '*';
        int r=6;
        for(int x =0; x<=5; x++) {
            for(int s=0; s<=r-x; s++){
                System.out.print(" ");
            }
            for(int i =1; i<=(2*x + 1); i++) {

           System.out.print(ch);
            }
            System.out.println();
        }
    }
}
