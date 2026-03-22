import java.util.*;

class factorialprogram
{
    // PSEUDOCODE:
    /*
    FUNCTION fact(n : INTEGER) RETURNS INTEGER
        DECLARE d : INTEGER
        SET d := 1

        FOR i := 1 TO n DO
            SET d := d * i
        END FOR

        RETURN d
    END FUNCTION

    BEGIN
        DECLARE result : INTEGER

        SET result := fact(5)

        PRINT result
    END
    */

    // Function to calculate factorial
    static int fact(int n)
    {
        int d = 1;

        for(int i = 1; i <= n; i++)
        {
            d = d * i;
        }

        return d;
    }

    public static void main(String args[])
    {
        int result = fact(5);
        System.out.println(result);
    }
}