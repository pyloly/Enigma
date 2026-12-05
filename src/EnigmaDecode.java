import java.util.Arrays;

public class EnigmaDecode {


    public static long findKey(int[] rotors, int[] positions, String reflector) {
        for (long key = 0; key < 1000000; key++) {
            EnigmaKey.Settings s = EnigmaKey.rotarKey(key);
            if (Arrays.equals(s.rotors, rotors)
                    && Arrays.equals(s.positions, positions)
                    && s.reflector.equals(reflector)) {
                return key;
            }
        }
        throw new RuntimeException("Key not found");
    }
}
