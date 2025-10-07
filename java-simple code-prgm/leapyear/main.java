import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the year :");
        int num = sc.nextInt();
        if ((num % 4 == 0 && num % 100 != 0) || (num % 400 == 0)) {
            System.out.println(num + " is a Leap Year");
        } else {
            System.out.println(num + " is not a Leap Year");
        }
        sc.close();
    }
}
