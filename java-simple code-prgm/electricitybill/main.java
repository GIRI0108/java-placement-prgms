import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("ELECTRICITY BILL CALCULATOR");
        System.out.print("Enter the units consumed: ");

        double unit = sc.nextDouble();
        double billamt = 0; // Declare before using

        // Calculate base bill
        if (unit <= 100) {
            billamt = unit * 5;
        } else if (unit > 100 && unit <= 300) {
            billamt = unit * 7;
        } else if (unit > 300) {
            billamt = unit * 10;
        }

        System.out.println("Bill amount for the total units consumed: " + billamt);

        if (billamt > 2000) {
            double surcharge = billamt * 0.10;
            double totalbill = billamt + surcharge;
            System.out.println("Total bill amount after adding surcharge: " + totalbill);
        }

        sc.close();
    }
}
