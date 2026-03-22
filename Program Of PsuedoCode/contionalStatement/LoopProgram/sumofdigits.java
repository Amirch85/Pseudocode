package contionalStatement.LoopProgram;

import java.util.*;

class sumofdigits
{
    // PSEUDOCODE:
    /*
    DECLARE n : INTEGER
    DECLARE r : INTEGER
    DECLARE sum : INTEGER

    SET n := 1234
    SET sum := 0

    WHILE n > 0
        r := n MOD 10
        sum := sum + r
        n := n / 10
    END WHILE

    PRINT sum
    */

    public static void main(String args[])
    {
        int n=1234;
        int r,sum=0;

        while(n>0)
        {
            r=n%10;
            sum=sum+r;
            n=n/10;
        }

        System.out.println(sum);
    }
}