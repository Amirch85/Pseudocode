package Procedure;

import java.util.*;

class additionprocedure
{
    // PSEUDOCODE:
    /*
    PROCEDURE add(a : INTEGER, b : INTEGER)

        PRINT a + b

    END PROCEDURE


    BEGIN
        CALL add(10, 20)
    END
    */

    static void add(int a, int b)
    {
        System.out.println(a + b);
    }

    public static void main(String args[])
    {
        add(10, 20);
    }
}