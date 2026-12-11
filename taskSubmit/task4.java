package taskSubmit;

public class task4 {
    public static void main(String[] args) {
        String word = "racecar";
        StringBuilder sb = new StringBuilder();
        sb.append(word);
        
        if (word.equals(sb.reverse().toString())) {
            System.out.println(word + " is a palindrome.");
        } else {
            System.out.println(word + " is not a palindrome.");
        }
    }
}
