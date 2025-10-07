import java.util.Scanner;
public class Main{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int totalmarks=0;
        System.out.println("Enter the marks of five subject:");
        for(int i=1;i<=5;i++){
            System.out.print("Subject "+i+":");
            int marks = sc.nextInt();
            totalmarks += marks;
        }

        System.out.println("Total marks:" +totalmarks);

        int avg = totalmarks/5;
        System.out.println("Average marks: "+avg);
        if (avg>=90){
            System.out.println("Grade A+");
        }
        else if (avg>=80 && avg<90){
            System.out.println("Grade A");
        }
        else if (avg>=70 && avg<80){
            System.out.println("Grade B");
        }
        else if (avg>=60 && avg<70){
            System.out.println("Grade C");
        }
        else{
            System.out.println("Grade FAIL");
        }

        sc.close();
    }

}