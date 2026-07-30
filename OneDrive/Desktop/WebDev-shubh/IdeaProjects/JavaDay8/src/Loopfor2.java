// TOPIC => INFINITE LOOP

  public class Loopfor2{
    public static void main(String[] args) {
        for(int i=1; i<=5;){
            System.out.println(i);
        }
    }
}
//program will run till infinity
// because I didn't give change like i++ or i-- to the function
// which does not change value of i
//so it will always be equal to 1 and be less than 5
// this will lead to repetition of 1 to infinity.