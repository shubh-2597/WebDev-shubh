public class Main7{
    public static void main(String[] args) {
        char ch= '*';
        int x=0;
        while(x<=6) {
            int s = 0;
            while(s<=6-x) {
                System.out.print(" ");
                s++;
            }
            int i=1;
            while(i<=(2*x + 1)) {
                System.out.print(ch);
                i++;
            }
            System.out.println();  x++;
        }

    }
}