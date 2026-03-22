package contionalStatement;

import java.util.*;

class ladderprogram
{
    // PSEUDOCODE:
    /*
    DECLARE marks : INTEGER

    SET marks := 75

    IF marks >= 90 THEN
        PRINT "A+"
    ELSE IF marks >= 80 THEN
        PRINT "A"
    ELSE IF marks >= 70 THEN
        PRINT "B"
    ELSE IF marks >= 60 THEN
        PRINT "C"
    ELSE
        PRINT "Fail"
    END IF
    */

    public static void main(String args[])
    {
        int marks=75;

        if(marks>=90)
        System.out.println("A+");

        else if(marks>=80)
        System.out.println("A");

        else if(marks>=70)
        System.out.println("B");

        else if(marks>=60)
        System.out.println("C");

        else
        System.out.println("Fail");
    }
}