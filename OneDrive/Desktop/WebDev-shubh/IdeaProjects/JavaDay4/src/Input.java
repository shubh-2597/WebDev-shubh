import java.util.Scanner;

public class Input {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter first integer :");
        // this will directly get printed to output
        int num1 = sc.nextInt();
        // this will ask the user for an input
        // then after enter it will do the next steps
        System.out.println("Enter second integer :");
        // this will again go to output after user press enter
        // after putting the value in
        int num2 = sc.nextInt();
        // here it will ask for second input

        System.out.println("NUM1 = " + num1);
        // first output
        System.out.println("NUM2 = " + num2);
        // second output

        /* Learning one more way to do the same*/

        System.out.println("NUM1 = " + num1 + ", NUM2 = " + num2);
        // this will give output in same line
        System.out.println("NUM1 = " + num1 + "\nNUM2 = " + num2);
        // this \n will change the line in the output
    }
}
/* if i enter the first value and give the
second value after that with a space
it will consider as 2 inputs for the 2 variables
 */