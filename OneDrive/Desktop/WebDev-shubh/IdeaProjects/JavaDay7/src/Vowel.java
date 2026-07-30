import java.util.Scanner;
public class Vowel {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char ch = sc.next().charAt(0);
      /*  switch (ch) {
            case ('a' | 'A') -> System.out.println("Vowel");
            case ('e' | 'E')-> System.out.println("Vowel");
            case ('i' | 'I') -> System.out.println("Vowel");
            case ('o' | 'O') -> System.out.println("Vowel");
            case ('u' | 'U') -> System.out.println("Vowel");
            default -> System.out.println("Consonent");
        }
*/

        switch (ch) {
            case 'a', 'e', 'i', 'o', 'u' -> System.out.println("Vowel");
            default -> System.out.println("Consonent");

        }
    }
}