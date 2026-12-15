import java.util.Scanner;

public class task7 {
    public static int add(int a, int b) {
            return a + b;
    }

    public static int subtract(int a, int b) {
            return a - b;
    }

    public static int multiply(int a, int b) {
            return a * b;
    }
    
    public static double divide(int a, int b) {
        return (double) a / b;
    }
    
    public static void main(String[] args) {
        // Perform 4 basic arithmetic operations using methods on two numbers and display the results.
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the first number: ");
        int firstNum = sc.nextInt();
        System.out.print("Enter the second number: ");
        int secondNum = sc.nextInt();

        System.out.println("Addition: " + add(firstNum, secondNum));
        System.out.println("Subtraction: " + subtract(firstNum, secondNum));
        System.out.println("Multiplication: " + multiply(firstNum, secondNum));
        System.out.println("Division: " + divide(firstNum, secondNum));

        sc.close();
    }
}
