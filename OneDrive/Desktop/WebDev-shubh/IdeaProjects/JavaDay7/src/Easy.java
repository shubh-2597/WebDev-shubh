// using -> instead of : to make it less repetitive
// we don't have to use break for it

import java.util.Scanner;
public class Easy {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int dayNum = sc.nextInt();
        String dayName = "";
        switch (dayNum)  {
          case 1 ->
                  dayName = "Monday";
          case 2 ->
                  dayName = "Tuesday";
          case 3 ->
                  dayName = "Wednesday";
          case 4 ->
                  dayName = "Thursday";
          case 5 ->
                  dayName = "Friday";
          case 6 ->
                  dayName = "Saturday";
          case 7 ->
                  dayName = "Sunday";

            default -> System.out.println("Invalid");
        }
        System.out.println(dayName);
    }
}