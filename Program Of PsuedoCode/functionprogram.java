import java.util.*;

class functionprogram
{
    // PSEUDOCODE:
    /*
    FUNCTION fun(a : INTEGER, b : INTEGER, c : INTEGER) RETURNS INTEGER

        FOR c := 3 TO 5 DO

            SET a := (c + 8) * b

            IF (a + b) > (c + a) THEN
                SET b := (a + 11) + c
            ELSE
                SET c := b + b
                SET a := 3 + b
                CONTINUE
            END IF

        END FOR

        RETURN a + b
    END FUNCTION


    BEGIN
        DECLARE result : INTEGER

        SET result := fun(4, 4, 7)

        PRINT result
    END
    */

    // Function with three parameters
    static int fun(int a, int b, int c)
    {
        for(c = 3; c <= 5; c++)
        {
            a = (c + 8) * b;

            if((a + b) > (c + a))
            {
                b = (a + 11) + c;
            }
            else
            {
                c = b + b;
                a = 3 + b;
                continue;
            }
        }

        return a + b;
    }

    public static void main(String args[])
    {
        int result = fun(4,4,7);
        System.out.println(result);
    }
}