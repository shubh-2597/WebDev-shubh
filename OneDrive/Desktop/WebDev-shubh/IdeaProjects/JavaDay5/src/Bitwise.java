public class Bitwise {
    public static void main(String[] args) {
        System.out.println(4 & 5); //AND(&)
        /* Bitwise AND(&)-- binary of these numbers
        is taken, & takes 0 if there are alternate
             numbers and when both are 0
             it takes 1 when both numbers are 1
             4 - 100
             5 - 101
           4&5 - 100
         */
        System.out.println(4 | 5); //Bitwise OR (|)
        /* Bitwise OR(|) -- binary of the numbers is taken,
                     | takes 1 if either of numbers is 1 also
                       when both numbers are 1.
           it takes 0 when both are 0.
                4 - 100
                5 - 101
              4|5 - 101
         */
        System.out.println(4 ^ 5); //Bitwise XOR (^)
        /* Bitwise XOR(^) -- binary of the numbers is taken,
           gives 1 if both numbers are different,
          gives 0 when both numbers are same.
          4 - 100
          5 - 101
        4^5 - 001
         */
        System.out.println(~5); // Bitwise NOT (~)
        /* it is used to find binary of negative numbers
           it alters the binary digit from 0 to 1 and 1 to 0
           and the add 1 to it.
           5 - 00000101      (8 digits because 1byte=8bits)
          ~5 - 11111010 = -6
         */
        // TRICK - ~n = -(n+1)

        System.out.println(8<<1); // Bitwise LeftShift (<<)
          /* is shifts the whole binary number to the left
             8 - 00001000
          8<<1 - 00010000 = 16
          8<<2 - 00100000 = 32
          it will shift number of positon written next to it.
           */
        //TRICK - n<<r = n*(2^r)

        System.out.println(4>>1); // Bitwise RightShift (>>)
        /* is shifts the whole binary number to the right
             8 - 00001000
          8>>1 - 00000100 = 4
          8<<2 - 00000010 = 2
          it will shift number of position written next to it.
           */
        //TRICK - n>>r = n/(2^r)
    }
}