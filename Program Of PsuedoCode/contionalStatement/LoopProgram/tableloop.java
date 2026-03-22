package contionalStatement.LoopProgram;

import java.util.*;

class tableloop
{
    // PSEUDOCODE:
    /*
    DECLARE num : INTEGER
    DECLARE i : INTEGER

    SET num := 5

    FOR i := 1 TO 10
        PRINT num * i
    END FOR
    */

    public static void main(String args[])
    {
        int num=5;

        for(int i=1;i<=10;i++)
        {
            System.out.println(num*i);
        }
    }
}