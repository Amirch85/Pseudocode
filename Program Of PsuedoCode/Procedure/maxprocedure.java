package Procedure;

import java.util.*;

class maxprocedure
{
    // PSEUDOCODE:
    /*
    PROCEDURE max(a : INTEGER, b : INTEGER)

        IF a > b THEN
            PRINT a
        ELSE
            PRINT b
        END IF

    END PROCEDURE


    BEGIN
        CALL max(5, 8)
    END
    */


    static void max(int a, int b)
    {
        if(a > b)
            System.out.println(a);
        else
            System.out.println(b);
    }

    public static void main(String args[])
    {
        // CALL max(5, 8)
        max(5, 8);
    }
}