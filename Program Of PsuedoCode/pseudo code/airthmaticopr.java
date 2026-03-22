
//SWITCH AND CASE
/*DECLARE x : INTEGER
DECLARE a : INTEGER
DECLARE b : INTEGER
READ x,a,b
CASE OF x
    1:PRINT a+b
    2:PRINT a-b
    3:PRINT a*b
    4:PRINT a/b
    5:PRINT a MOD b
OTHERWISE
    PRINT"WRONG"
END CASE */
 
//CODE

    
import java.util.*;
public class airthmaticopr {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the value of a and b");
        int a = sc.nextInt();
        int b = sc.nextInt();
        System.out.println("select the operation");
        int x = sc.nextInt();
        switch(x){
            case 1: System.out.println(a+b);
            case 2: System.out.println(a-b);
            case 3: System.out.println(a*b);
            case 4: System.out.println(a/b);
            case 5: System.out.println(a%b);
            break;
            default :
            System.out.println("wrong");
        }
    }
}
