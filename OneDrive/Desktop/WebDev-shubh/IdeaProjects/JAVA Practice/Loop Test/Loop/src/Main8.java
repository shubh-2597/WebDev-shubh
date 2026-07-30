public class Main8 {
    public static void main(String[] args){
        char ch= '*';
        int x =0;
        do{
            int s = 0;
            do{
                System.out.print(" ");
                s++;
            } while(s<=6-x);

        int i = 1;
        do{
            System.out.print(ch);
            i++;
        }while(i<=2*x + 1);
        System.out.println();
       x++;
        } while(x<=6);
    }
}