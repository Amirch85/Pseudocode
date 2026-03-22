package Procedure;

import java.util.*;

class simpleinterestprocedure
{
    // PSEUDOCODE:
    /*
    PROCEDURE simpleInterest(p : REAL, r : REAL, t : REAL)

        DECLARE si : REAL
        SET si := (p * r * t) / 100

        PRINT si

    END PROCEDURE


    BEGIN
        CALL simpleInterest(1000, 2.5, 3)
    END
    */

    // Java Implementation
    static void simpleinterest(double p, double r, double t)
    {
        double si;
        si = (p * r * t) / 100;
        System.out.println(si);
    }

    public static void main(String args[])
    {
        // CALL simpleInterest(1000, 2.5, 3)
        simpleinterest(1000, 2.5, 3);
    }
}