import java.util.Scanner;
public class Main{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a name of the employee:");
        String name = sc.nextLine();
        System.out.println("Enter the salary of the employee:");
        double salary = sc.nextDouble();
        System.out.println("Enter the years of experience of the employee:");
        int years = sc.nextInt();

        if (years>5){
            double bonus = salary * 0.15;
            double totalsalary = salary + bonus;
            System.out.println("Total salary after adding bonus: " + totalsalary);
        }
        else if (years >= 3){
            double bonus = salary * 0.10;
            double totalsalary = salary + bonus;
            System.out.println("Total salary after adding bonus: " + totalsalary);
        }
        else {
            double bonus = salary * 0.05;
            double totalsalary  = salary + bonus;
            System.out.println("Total salary after adding bonus: " + totalsalary);
        }

        sc.close();
    }

}