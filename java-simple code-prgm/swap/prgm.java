import java.util.*;

public class prgm {
    public static void main(String[]args){
         Scanner sc = new Scanner(System.in);

        System.out.print("Enter a value for A:");
        int a =  sc.nextInt();

        System.out.print("Enter a value for B:");
        int b =  sc.nextInt();

        int temp = a;
        a = b;
        b = temp;

        System.out.println("Before swapping:");
        System.out.println("Value of A:" + b);
        System.out.println("Value of B:" + a);

        System.out.println("After swapping:");
        System.out.println("Value of A: " + a);
        System.out.println("Value of B: " + b);
        sc.close();

    }

    
}
