package taskSubmit;
import java.util.Scanner;

public class task2 {
    public static void main(String[] args) {
        System.out.println("For the Year 2027");
        System.out.print("Enter a month value: ");
        Scanner input = new Scanner(System.in);
        int MonthValue = input.nextInt();
        String MonthValueOdd = "31 days";
        String MonthValueEven = "30 days";
    

        switch (MonthValue) {
            case 1 -> System.out.println("January has " + MonthValueOdd);
            case 2 -> System.out.println("February has " + "28 days");
            case 3 -> System.out.println("March has " + MonthValueOdd);
            case 4 -> System.out.println("April has " + MonthValueEven);
            case 5 -> System.out.println("May has " + MonthValueOdd);
            case 6 -> System.out.println("June has " + MonthValueEven);
            case 7 -> System.out.println("July has " + MonthValueOdd);
            case 8 -> System.out.println("August has " + "31 days");
            case 9 -> System.out.println("September has " + MonthValueEven);
            case 10 -> System.out.println("October has " + MonthValueOdd);
            case 11 -> System.out.println("Novermber has " + MonthValueEven);
            case 12 -> System.out.println("December has " + MonthValueOdd);
        }
        
    }
}

