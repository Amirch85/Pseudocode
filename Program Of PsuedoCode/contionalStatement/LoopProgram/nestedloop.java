package contionalStatement.LoopProgram;

import java.util.*;

class nestedloop
{
    // PSEUDOCODE:
    /*
    DECLARE i, j : INTEGER

    FOR i := 1 TO 2
        FOR j := 1 TO 2
            PRINT i, j
        END FOR
    END FOR
    */

    public static void main(String args[])
    {
        for(int i=1;i<=2;i++)
        {
            for(int j=1;j<=2;j++)
            {
                System.out.println(i+" "+j);
            }
        }
    }
}