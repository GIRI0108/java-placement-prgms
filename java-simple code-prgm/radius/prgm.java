import java.util.*;

public class prgm {
    public static void main(String[] args){
        Scanner sc = new Scanner (System.in);
        System.out.println("ENTER RADIUS OF THE CIRCLE:");
        double r = sc.nextDouble();
        
        System.out.println("entered eadius of circle:" + r);

        double area = 3.14 * r * r;
        System.out.println("AREA OF CIRCLE:");
        System.out.println(area);

        sc.close();

    }
    
}
