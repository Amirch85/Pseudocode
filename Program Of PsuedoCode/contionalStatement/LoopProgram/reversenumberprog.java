package contionalStatement.LoopProgram;

import java.util.*;

class reversenumberprog
{
    // PSEUDOCODE:
    /*
    DECLARE n : INTEGER
    DECLARE r : INTEGER
    DECLARE rev : INTEGER

    SET n := 1234
    SET rev := 0

    WHILE n > 0
        r := n MOD 10
        rev := rev * 10 + r
        n := n / 10
    END WHILE

    PRINT rev
    */

    public static void main(String args[])
    {
        int n=1234;
        int r,rev=0;

        while(n>0)
        {
            r=n%10;
            rev=rev*10+r;
            n=n/10;
        }

        System.out.println(rev);
    }
}