public class PalindromeCheckerApp {

    public static void main(String[] args) {

        // Program starts
        System.out.println("Palindrome Checker");

        // Hardcoded string
        String text = "madam";

        // Reverse the string
        String reversed = "";
        for(int i = text.length() - 1; i >= 0; i--) {
            reversed = reversed + text.charAt(i);
        }

        // Check if palindrome
        if(text.equals(reversed)) {
            System.out.println(text + " is a Palindrome");
        } else {
            System.out.println(text + " is NOT a Palindrome");
        }

        // Program exits
        System.out.println("Program Ended");
    }
}