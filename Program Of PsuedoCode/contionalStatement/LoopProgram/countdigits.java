package contionalStatement.LoopProgram;

import java.util.*;

class countdigits
{
    // PSEUDOCODE:
    /*
    DECLARE n : INTEGER
    DECLARE count : INTEGER

    SET n := 12345
    SET count := 0

    WHILE n > 0
        n := n / 10
        INCREMENT count
    END WHILE

    PRINT count
    */

    public static void main(String args[])
    {
        int n=12345;
        int count=0;

        while(n>0)
        {
            n=n/10;
            count++;
        }

        System.out.println(count);
    }
}