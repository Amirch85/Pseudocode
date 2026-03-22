package Procedure;

import java.util.*;

class triangleprocedure
{
    // PSEUDOCODE:
    /*
    PROCEDURE areaOfTriangle(base : REAL, h : REAL)

        DECLARE a : REAL
        SET a := 1/2 * base * h

        PRINT a

    END PROCEDURE


    BEGIN
        CALL areaOfTriangle(5, 4)
    END
    */

  
    static void area(double b, double h)
    {
        double a;
        a = 0.5 * b * h;
        System.out.println(a);
    }

    public static void main(String args[])
    {
        // CALL areaOfTriangle(5, 4)
        area(5, 4);
    }
}