import java.util.*;

class functionexample
{
    // PSEUDOCODE:
    /*
    FUNCTION fun(a : INTEGER, b : INTEGER) RETURNS INTEGER
        DECLARE c : INTEGER

        SET c := a + a + b + b

        SET b := c + c + b + b

        SET a := b - 9

        RETURN a + b
    END FUNCTION

    BEGIN
        DECLARE result : INTEGER

        SET result := fun(7, 4)

        PRINT result
    END
    */

    // Function with two parameters
    static int fun(int a, int b)
    {
        int c;

        c = a + a + b + b;

        b = c + c + b + b;

        a = b - 9;

        return a + b;
    }

    public static void main(String args[])
    {
        int result = fun(7, 4);
        System.out.println(result);
    }
}