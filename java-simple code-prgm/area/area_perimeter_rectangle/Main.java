import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("ENTER THE LENGHT(l):");
        int l = sc.nextInt();
        System.out.println("ENTER THE BREADTH(b):");
        int b = sc.nextInt();
        System.out.println("To find the area and rectangale(area/perimeter):");
        String find = sc.next();
        
        switch(find){
            case "area": 
                double area = l*b;
                System.out.println("Area of the Rectangle is :" + area);
                break;
            
            case "perimeter":
                double peri = 2*(l+b);
                System.out.println("Perimeter of the Rectangle is :" + peri);
                break;
            
        }
        sc.close();
        }
}