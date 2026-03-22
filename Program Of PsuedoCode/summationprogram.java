import java.util.*;

class seriesprogram
{
    // PSEUDOCODE:
    /*
    FUNCTION series(n : INTEGER) RETURNS REAL

        DECLARE sum : REAL
        SET sum := 0

        FOR i := 1 TO n DO
            SET sum := sum + 1/i
        END FOR

        RETURN sum
    END FUNCTION


    BEGIN
        DECLARE result : REAL

        SET result := series(10)

        PRINT result
    END
    */

    // Function to calculate series: 1 + 1/2 + 1/3 + ... + 1/n
    static double series(int n)
    {
        double sum = 0;

        for(int i = 1; i <= n; i++)
        {
            sum = sum + 1.0 / i;
        }

        return sum;
    }

    public static void main(String args[])
    {
        double result = series(10);
        System.out.println(result);
    }
}