import java.util.Scanner;
public class Main{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int totalproduct = 0;
        int totalamt = 0;
        System.out.println("Enter the number of products purchased amount:");
        int num = sc.nextInt();
        for(int i=1;i<=num;i++){
            System.out.print("Products Amount "+i+":");
            int amt = sc.nextInt();
            totalamt += amt;
            
        }

        System.out.println("Total product:" +num);
        System.out.println("TOtal amount: $ " + totalamt );

        if (totalamt > 5000 ){
            double disamt = totalamt * 0.20;
            double totalamount = totalamt - disamt;
            System.out.println("Discount amount : " + disamt);
            System.out.println("The Amount to be paid : " + totalamount);

        }
        else if (totalamt >= 2000){
            double disamt = totalamt * 0.10;
            double totalamount = totalamt - disamt;
            System.out.println("The Amount to be paid : " + totalamount);

        }
        else {
            System.out.println("NO DISCOUNT ");
            System.out.println("The Amount to be paid : " + totalamt);
        }

        sc.close();
    }

}