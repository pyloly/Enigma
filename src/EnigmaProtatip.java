import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class EnigmaProtatip {

    static final String ALPHABET = "ABCDEFGHIJKLMNOPQRSTUVWXYZ!@#$%^&*+-/? ";

    public static String generateCipher(long key) {
        List<Character> letters = new ArrayList<>();
        for (char c : ALPHABET.toCharArray()) {
            letters.add(c);
        }
        Collections.shuffle(letters, new Random(key));

        String cipher = "";
        for (char c : letters) {
            cipher += c;
        }
        return cipher;
    }

    public static String encrypt(String text, String cipher) {
        String result = "";
        for (char c : text.toUpperCase().toCharArray()) {
            int i = ALPHABET.indexOf(c);
            if (i >= 0) {
                result += cipher.charAt(i);
            } else {
                result += c;
            }
        }
        return result;
    }

    public static String decrypt(String text, String cipher) {
        String result = "";
        for (char c : text.toCharArray()) {
            int i = cipher.indexOf(c);
            if (i >= 0) {
                result += ALPHABET.charAt(i);
            } else {
                result += c;
            }
        }
        return result;
    }
}
