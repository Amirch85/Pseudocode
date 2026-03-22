package contionalStatement;

import java.util.*;

class ifelseprogram
{
    // PSEUDOCODE:
    /*
    DECLARE a : INTEGER

    SET a := 5

    IF a MOD 2 = 0 THEN
        PRINT "Even Number"
    ELSE
        PRINT "Odd Number"
    END IF
    */

    public static void main(String args[])
    {
        int a=5;

        if(a%2==0)
        {
            System.out.println("Even Number");
        }
        else
        {
            System.out.println("Odd Number");
        }
    }
}