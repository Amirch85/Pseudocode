import java.util.*;

class reversenumber
{
    // Function to reverse a number
    static int reverse(int n)
    {
        // PSEUDOCODE:
        // DECLARE r : INTEGER
        // DECLARE b : INTEGER
        // SET b := 0
        int r;
        int b = 0;

        // WHILE n > 0
        while(n > 0)
        {
            // r := n MOD 10
            r = n % 10;

            // b := b * 10 + r
            b = b * 10 + r;

            // n := n / 10
            n = n / 10;
        }
        // END WHILE

        // RETURN b
        return b;
    }

    public static void main(String args[])
    {
        // PSEUDOCODE:
        // CALL reverse(1234)
        // PRINT result

        System.out.println(reverse(1234));
    }
}