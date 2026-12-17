import java.util.Scanner;

public class task7 {
        interface operation{
            double apply(double a, double b);
        }
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the first number: ");
        double firstNum = sc.nextDouble();
        System.out.print("Enter the second number: ");
        double secondNum = sc.nextDouble();

        operation addition = (a, b) -> a + b;
        operation subtraction = (a, b) -> a - b;
        operation multiplication = (a, b) -> a * b;
        operation division = (a, b) -> b == 0 ? Double.NaN : a / b;

        System.out.println("Addition: " + addition.apply(firstNum, secondNum));
        System.out.println("Subtraction: " + subtraction.apply(firstNum, secondNum));
        System.out.println("Multiplication: " + multiplication.apply(firstNum, secondNum));
        System.out.println("Division: " + division.apply(firstNum, secondNum));

        sc.close();
    }
}
