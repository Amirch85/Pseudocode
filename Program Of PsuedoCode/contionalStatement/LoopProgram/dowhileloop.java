package contionalStatement.LoopProgram;

import java.util.*;

class dowhileloop
{
    // PSEUDOCODE:
    /*
    DECLARE i : INTEGER

    SET i := 1

    DO
        PRINT i
        INCREMENT i
    WHILE i <= 10
    */

    public static void main(String args[])
    {
        int i=1;

        do
        {
            System.out.println(i);
            i++;
        }
        while(i<=10);
    }
}