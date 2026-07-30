import java.util.Scanner;

public class Name {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your name : ");
        String name = sc.nextLine();
        System.out.println("Enter your age : ");
        int age = sc.nextInt();
        sc.nextLine();
        System.out.println("Enter your Hobbies : ");
        String hobbie = sc.nextLine();
        /* if i run it like this it will not ask me for my hobbie
         because i used nextline method which
         enter and space are considered as characters in the input
         which automatically fills the empty space of hobbie
         when user press enter after putting in the name
         */
        /* to solve this issue we use one more nextline method
            which will we empty to use the enter
            and let the user enter the hobbie too
         */

        System.out.println("Hello " + name + " you are " + age + " years old and your hobbie is " + hobbie + ".");

    }
}