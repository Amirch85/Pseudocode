package contionalStatement.LoopProgram;

import java.util.*;

class palindromenumberprog
{
    // PSEUDOCODE:
    /*
    DECLARE n : INTEGER
    DECLARE r : INTEGER
    DECLARE rev : INTEGER
    DECLARE temp : INTEGER

    SET n := 121
    SET temp := n
    SET rev := 0

    WHILE n > 0
        r := n MOD 10
        rev := rev * 10 + r
        n := n / 10
    END WHILE

    IF temp = rev THEN
        PRINT "Palindrome"
    ELSE
        PRINT "Not Palindrome"
    END IF
    */

    public static void main(String args[])
    {
        int n=121;
        int r,rev=0,temp=n;

        while(n>0)
        {
            r=n%10;
            rev=rev*10+r;
            n=n/10;
        }

        if(temp==rev)
        System.out.println("Palindrome");
        else
        System.out.println("Not Palindrome");
    }
}