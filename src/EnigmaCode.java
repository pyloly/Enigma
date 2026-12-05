import java.util.Scanner;

public class EnigmaCode {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Do you wanna start?: ");
        String a = in.nextLine();
        while (a.equalsIgnoreCase("yes") || a.equalsIgnoreCase("y")) {
            System.out.print("What would you like to do?: ");
            String userChoice = in.nextLine();

            if (userChoice.equalsIgnoreCase("hide") || userChoice.equalsIgnoreCase("h")) {
                System.out.print("Enter Text : ");
                String text = in.nextLine();

                long key = EnigmaKey.eKey();   // новый ключ для каждого сообщения
                String cipher = EnigmaProtatip.generateCipher(key);
                EnigmaKey.Settings s = EnigmaKey.rotarKey(key);

                String code = EnigmaMain.encode(s.positions)
                        + EnigmaProtatip.encrypt(text, cipher)
                        + s.rotors[0] + s.rotors[1] + s.rotors[2]
                        + s.reflector;
                System.out.println(code + "\n");
            }

            if (userChoice.equalsIgnoreCase("decode") || userChoice.equalsIgnoreCase("d")) {
                System.out.print("Enter Text : ");
                String text = in.nextLine();

                int n = text.length();
                String textRotors = text.substring(n - 4, n - 1);
                String textPositions = text.substring(0, 8);
                String reflector = text.substring(n - 1);

                int[] rotors = new int[3];
                for (int i = 0; i < 3; i++) {
                    rotors[i] = textRotors.charAt(i) - '0';   // символ-цифра -> число
                }
                int[] positions = EnigmaMain.decode(textPositions);

                long key = EnigmaDecode.findKey(rotors, positions, reflector);
                String cipher = EnigmaProtatip.generateCipher(key);

                String textOrigin = text.substring(8, n - 4);
                System.out.println(EnigmaProtatip.decrypt(textOrigin, cipher) + "\n");
            }
        }
    }
}
