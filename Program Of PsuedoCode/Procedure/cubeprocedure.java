package Procedure;

import java.util.*;

class cubeprocedure
{
    // PSEUDOCODE:
    /*
    PROCEDURE cube(n : INTEGER)

        PRINT n * n * n

    END PROCEDURE


    BEGIN
        CALL cube(3)
    END
    */


    static void cube(int n)
    {
        System.out.println(n * n * n);
    }

    public static void main(String args[])
    {
        // CALL cube(3)
        cube(3);
    }
}