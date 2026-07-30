public class Logical {
    public static void main(String[] args) {
        System.out.println(10< 20 || 200> 10);
        System.out.println(10>20 || 20>50);
        System.out.println(10< 20 && 200> 10);
        System.out.println(10>5 && 20>100);
        System.out.println(10>25 && 2<55);
        System.out.println(10>5 || 20>100);
        System.out.println(10>25 || 2 <55);
       int a =  10;
       int b =  20;
        System.out.println(a>= 10 || b< 30);
        System.out.println(a> 10 || b< 30);
        System.out.println(a> 10 && b< 30);
        System.out.println(a>= 10 && b< 30);
        System.out.println(a++ > 10 && b-- <20);
        System.out.println(a++ >= 10 && b-- <=20);
        System.out.println(a!=b);

    }
}