package contionalStatement.LoopProgram;

import java.util.*;

class armstrongnumber
{
    // PSEUDOCODE:
    /*
    DECLARE n : INTEGER
    DECLARE r : INTEGER
    DECLARE sum : INTEGER
    DECLARE temp : INTEGER

    SET n := 153
    SET temp := n
    SET sum := 0

    WHILE n > 0
        r := n MOD 10
        sum := sum + r*r*r
        n := n / 10
    END WHILE

    IF temp = sum THEN
        PRINT "Armstrong"
    ELSE
        PRINT "Not Armstrong"
    END IF
    */

    public static void main(String args[])
    {
        int n=153;
        int r,sum=0,temp=n;

        while(n>0)
        {
            r=n%10;
            sum=sum+r*r*r;
            n=n/10;
        }

        if(temp==sum)
        System.out.println("Armstrong");
        else
        System.out.println("Not Armstrong");
    }
}