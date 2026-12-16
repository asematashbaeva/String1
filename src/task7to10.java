import java.util.Scanner;

public class task7to10 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Task 7: Count vowels
        System.out.print("Enter a word: ");
        String word = input.nextLine();

        int vowels = 0;

        for (int i = 0; i < word.length(); i++) {
            char ch = Character.toLowerCase(word.charAt(i));

            if (ch == 'a' || ch == 'e' || ch == 'i' ||
                    ch == 'o' || ch == 'u') {
                vowels++;
            }
        }

        System.out.println("Vowels: " + vowels);


        // Task 8: Count digits
        System.out.print("Enter text: ");
        String text = input.nextLine();

        int digits = 0;

        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);

            if (ch >= '0' && ch <= '9') {
                digits++;
            }
        }

        System.out.println("Digits: " + digits);


        // Task 9: Reverse a word
        System.out.print("Enter a word to reverse: ");
        String word2 = input.nextLine();

        String reversed = "";

        for (int i = word2.length() - 1; i >= 0; i--) {
            reversed += word2.charAt(i);
        }

        System.out.println("Reversed: " + reversed);


    }
}