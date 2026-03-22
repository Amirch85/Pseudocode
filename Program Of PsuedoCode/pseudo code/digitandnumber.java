// CHECK THE DIGIT AND NUMBER
/*DECLARE num : INTEGER
DECLARE digit : INTEGER
DECLARE r : INTEGR
DECLARE found : BOOLEAN
found := TRUE
READ num
READ digit
WHILE num>0
    r := num MOD 10
    IF r==digit THEN
        found := TRUE
        BREAK
    END IF
    num := num/10
END WHILE
IF found == TRUE THEN
    PRINT "PRESENT"
ELSE
    PRINT "NOT PRESENT"
END IF */

//CODE
import java.util.*;

import javax.swing.plaf.TreeUI;
public class digitandnumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        int digit = sc.nextInt();
        boolean found = false;
        while (num>0) {
            int r = num%10;
            if(r==digit){
                found = true;
                break;
            } 
            num = num/10;
        }
        if(found == true) System.out.println("Number present");
        else System.out.println("Number not present");
    }
}
