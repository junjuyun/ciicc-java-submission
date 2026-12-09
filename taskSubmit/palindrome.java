package taskSubmit;

public class palindrome {
    public static void main(String[] args) {
        String reverseString = "level";
        String newReverseString = "";
        for (int i = reverseString.length() - 1; i >= 0; i--) {
            newReverseString += reverseString.charAt(i);
        }

        if (reverseString.equals(newReverseString)) {
            System.out.println("The string is a palindrome.");
        } else {
            System.out.println("The string is not a palindrome.");
        }
    }
}
