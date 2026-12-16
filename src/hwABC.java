import java.util.Scanner;

public class hwABC {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // A. Password Rules
        String correctPassword = "Comse2026";
        System.out.print("Enter password: ");
        String password = input.nextLine();
        boolean length = password.length() >= 8;
        boolean upper = false;
        boolean lower = false;
        boolean digit = false;

        for (int i = 0; i < password.length(); i++) {
            char ch = password.charAt(i);

            if (ch >= 'A' && ch <= 'Z') {
                upper = true;
            }

            if (ch >= 'a' && ch <= 'z') {
                lower = true;
            }

            if (ch >= '0' && ch <= '9') {
                digit = true;
            }
        }

        if (length && upper && lower && digit) {
            System.out.println("Password is valid");
        } else {
            System.out.println("Password is invalid");
        }


        // B. Simple Encoder
        System.out.print("\nEnter text to encode: ");
        String text = input.nextLine();

        String encoded = "";

        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);

            if (ch >= 'A' && ch <= 'Z') {
                if (ch == 'Z') {
                    ch = 'A';
                } else {
                    ch++;
                }
            }

            encoded += ch;
        }

        System.out.println("Encoded: " + encoded);


        // C. Character Frequency
        System.out.print("\nEnter a word: ");
        String word = input.nextLine();

        for (int i = 0; i < word.length(); i++) {
            char ch = word.charAt(i);
            boolean alreadyCounted = false;

            for (int j = 0; j < i; j++) {
                if (word.charAt(j) == ch) {
                    alreadyCounted = true;
                    break;
                }
            }

            if (!alreadyCounted) {
                int count = 0;

                for (int j = 0; j < word.length(); j++) {
                    if (word.charAt(j) == ch) {
                        count++;
                    }
                }

                System.out.println(ch + ": " + count);
            }
        }

    }
}