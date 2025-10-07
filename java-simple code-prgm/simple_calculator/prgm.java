import java.util.Scanner;

public class prgm {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Simple Calculator");
        System.out.println("ENTER THE FIRST NUMBER:");
        double A = sc.nextDouble();
        System.out.println("ENTER THE SECOND NUMBER:");
        double B = sc.nextDouble();
        System.out.println("The Numbers are: " + A + " , " + B);
        System.out.println("ENTER THE SYMBOL FOR THE OPERATION TO BE DONE (+, -, *, /):");
        String oper = sc.next();

        switch (oper) {
            case "+":
                double add = A + B;
                System.out.println("ADDITION OF NUMBERS: " + add);
                break;

            case "-":
                double sub = A - B;
                System.out.println("SUBTRACTION OF NUMBERS: " + sub);
                break;

            case "*":
                double mult = A * B;
                System.out.println("MULTIPLICATION OF NUMBERS: " + mult);
                break;

            case "/":
                if (B != 0) {
                    double div = A / B;
                    System.out.println("DIVISION OF NUMBERS: " + div);
                } else {
                    System.out.println("Cannot divide by zero");
                }
                break;

            default:
                System.out.println("Invalid operation!");
        }

        sc.close();
    }
}
