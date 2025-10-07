import java.util.Scanner;
public class Main{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the balance amount :");
        double bal = sc.nextDouble();
        System.out.println("Enter the amount to be withdraw");
        double wdr = sc.nextDouble();

        if (wdr <= bal){
            double withdraw_amt = bal - wdr ;
            System.out.println("Balance amount:" + bal);
            System.out.println("Withdraw amount:" + wdr);
            System.out.println("Amount after withdrawal:" + withdraw_amt);
            System.out.println("Amount Deducted Succesfully");

        }
        else {
            System.out.println("Invalid Balance");
            System.out.println("Avaliable Balance :" + bal);
        }
       

        sc.close();
    }

}