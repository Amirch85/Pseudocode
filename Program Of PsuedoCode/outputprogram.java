import java.util.*;

class outputprogram
{
    // PSEUDOCODE:
    /*
    FUNCTION fun(a : INTEGER, b : INTEGER, c : INTEGER) RETURNS INTEGER

        FOR c := 4 TO 8 DO
            SET a := (a + 11) + b
            SET a := (c + 3) + b
        END FOR

        SET b := (5 + 10) + a

        SET a := (10 + 8) + a

        FOR c := 2 TO 5 DO
            SET a := (10 + 2) * a
            SET b := (3 + 4) * a
        END FOR

        RETURN a + b
    END FUNCTION


    BEGIN
        DECLARE result : INTEGER

        SET result := fun(6, 9, 2)

        PRINT result
    END
    */

    static int fun(int a, int b, int c)
    {
        for(c = 4; c <= 8; c++)
        {
            a = (a + 11) + b;
            a = (c + 3) + b;
        }

        b = (5 + 10) + a;

        a = (10 + 8) + a;

        for(c = 2; c <= 5; c++)
        {
            a = (10 + 2) * a;
            b = (3 + 4) * a;
        }

        return a + b;
    }

    public static void main(String args[])
    {
        int result = fun(6,9,2);
        System.out.println(result);
    }
}