import java.util.*;

class seriesprogram
{
    // Function to calculate series: 1 + 1/2 + 1/3 + ... + 1/n
    static double series(int n)
    {
        // PSEUDOCODE:
        // DECLARE sum : REAL
        // SET sum := 0
        double sum = 0;

        // FOR i := 1 TO n
        for(int i = 1; i <= n; i++)
        {
            // sum := sum + 1/i
            sum = sum + 1.0 / i;
        }
        // END FOR

        // RETURN sum
        return sum;
    }

    public static void main(String args[])
    {
        // PSEUDOCODE:
        // CALL series(10)
        // PRINT result

        System.out.println(series(10));
    }
}