import java.util.Scanner;

public class task10to12 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Task 10: Palindrome Checker
        System.out.print("Enter a word: ");
        String word = input.nextLine();

        String reverse = "";

        for (int i = word.length() - 1; i >= 0; i--) {
            reverse += word.charAt(i);
        }

        if (word.equalsIgnoreCase(reverse)) {
            System.out.println("Palindrome: Yes");
        } else {
            System.out.println("Palindrome: No");
        }


        // Task 11: Count Words
        System.out.print("Enter a sentence: ");
        String sentence = input.nextLine();

        String[] words = sentence.trim().split("\\s+");

        if (sentence.trim().isEmpty()) {
            System.out.println("Words: 0");
        } else {
            System.out.println("Words: " + words.length);
        }


        // Task 12: Most Frequent Character
        System.out.print("Enter a word: ");
        String text = input.nextLine();

        int maxCount = 0;
        char mostFrequent = text.charAt(0);

        for (int i = 0; i < text.length(); i++) {
            int count = 0;

            for (int j = 0; j < text.length(); j++) {
                if (text.charAt(i) == text.charAt(j)) {
                    count++;
                }
            }

            if (count > maxCount) {
                maxCount = count;
                mostFrequent = text.charAt(i);
            }
        }

        if (text.length() > 0) {
            System.out.println("Most frequent character: " + mostFrequent);
            System.out.println("Count: " + maxCount);
        } else {
            System.out.println("Word is empty");
        }

    }
}

