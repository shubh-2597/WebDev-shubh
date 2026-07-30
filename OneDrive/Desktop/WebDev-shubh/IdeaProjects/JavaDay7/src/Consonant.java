import java.util.Scanner;


public class Consonant {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char ch = sc.next().charAt(0);
        switch (ch) {
            case 'b', 'c','d', 'f', 'g', 'h', 'j', 'k', 'l', 'm', 'n', 'p', 'q', 'r', 's', 't', 'v', 'w', 'x', 'y', 'z' ->
                    System.out.println("Consonant");
            default -> System.out.println("Vowel");
        }
    }
}