package detail;
import java.util.Scanner;
public class prgm1 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the name: ");
        String name = sc.nextLine();

        System.out.println("Enter the email: ");
        String email = sc.nextLine();

        System.out.println("Enter the password: ");
        String password = sc.nextLine();

System.out.println("ENTERED DETAILS ARE:");
        System.out.println("Name: " + name);
        System.out.println("Email: " + email);
        System.out.println("Password: " + password);

        sc.close();
    }

}