// area and circumference of circle

/*DECLARE radius : REAL
DECLEARE area : REAL
DECLARE circum : REAL
READ radius
area := 3.14*radius*radius
circum := 2*3.14*radius
PRINT area
PRINT circum */

// CODE
import java.util.*;
public class circle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double radius, area, circum;
        radius = sc.nextDouble();
        area = 3.14*radius*radius;
        circum = 2*3.14*radius;
        System.out.println(area);
        System.out.println(circum);
    }
}
