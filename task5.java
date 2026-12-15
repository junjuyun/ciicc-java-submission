import java.util.Scanner;

public class task5 {
    public static void main(String[] args) {

     // Check whose largest number in 3 inputs and if all are equal
    Scanner sc = new Scanner(System.in);

    System.out.println("Input three numbers: " );
    System.out.print("First number: ");
    int firstNum = sc.nextInt();
    System.out.print("Second number: ");
    int secondNum = sc.nextInt();
    System.out.print("Third number: ");
    int thirdNum = sc.nextInt();


    if (firstNum == secondNum && secondNum == thirdNum) {
        System.out.println("All numbers are equal.");
    } else if (firstNum >= secondNum && firstNum >= thirdNum) {
        System.out.println("The largest number is: " + firstNum);
    } else if (secondNum >= firstNum && secondNum >= thirdNum) {
        System.out.println("The largest number is: " + secondNum);
    } else {
        System.out.println("The largest number is: " + thirdNum);
    }   

    sc.close();
    
    }
}


