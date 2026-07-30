// TOPIC -> Switch Fall Through
 //                  (if not use break it would run the case till there is a break)


import java.util.Scanner;
public class Fall {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int dayNum = sc.nextInt();
        String dayName = "";
        switch (dayNum) {
                case 1 :
                dayName = "Monday";
                break;

                case 2 :
                dayName = "Tuesday";
                // when i run day = 2 it gives me wednesday becuase break is not there

                case 3 :
                dayName = "Wednesday";
                break;

                case 4 :
                dayName = "Thursday";
                break;

                case 5 :
                dayName = "Friday";
                break;

                case 6 :
                dayName = "Saturday";
                break;

                case 7 :
                dayName = "Sunday";
                break;

            default:
                System.out.println("Invalid");
        }
        System.out.println(dayName);


    }
}