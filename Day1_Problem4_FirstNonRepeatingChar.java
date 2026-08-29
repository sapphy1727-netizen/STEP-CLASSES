public class Day1_Problem4_FirstNonRepeatingChar {

    static char findFirstNonRepeatingChar(String text) {
        int[] frequency = new int[256]; // covers standard ASCII/extended-ASCII characters

        for (int i = 0; i < text.length(); i++) {
            frequency[text.charAt(i)]++;
        }

        for (int i = 0; i < text.length(); i++) {
            if (frequency[text.charAt(i)] == 1) {
                return text.charAt(i);
            }
        }

        return '\0'; // sentinel meaning "no non-repeating character found"
    }

    static void printFirstNonRepeatingChar(String text) {
        char result = findFirstNonRepeatingChar(text);
        if (result == '\0') {
            System.out.println("No Non-Repeating Character Found");
        } else {
            System.out.println("First Non-Repeating Character: '" + result + "'");
        }
    }

    public static void main(String[] args) {
        System.out.println("Input: \"swiss\"");
        printFirstNonRepeatingChar("swiss");

        System.out.println("\nInput: \"aabbcc\"");
        printFirstNonRepeatingChar("aabbcc");
    }
}