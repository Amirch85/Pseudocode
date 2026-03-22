package contionalStatement.LoopProgram;

import java.util.*;

class factorialnumber
{
    // PSEUDOCODE:
    /*
    DECLARE n : INTEGER
    DECLARE fact : INTEGER
    DECLARE i : INTEGER

    SET n := 5
    SET fact := 1

    FOR i := 1 TO n
        fact := fact * i
    END FOR

    PRINT fact
    */

    public static void main(String args[])
    {
        int n=5;
        int fact=1;

        for(int i=1;i<=n;i++)
        {
            fact=fact*i;
        }

        System.out.println(fact);
    }
}