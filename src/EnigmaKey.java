import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class EnigmaKey {


    public static class Settings {
        public int[] rotors = new int[3];
        public int[] positions = new int[3];
        public String reflector;
    }


    public static long eKey() {
        LocalDateTime t = LocalDateTime.now();
        long microsecond = t.getNano() / 1000;
        return (t.getYear() + t.getMonthValue() + t.getDayOfMonth()
                + t.getHour() + t.getMinute() + t.getSecond()
                + microsecond * 10000) / 10000;
    }

    public static Settings rotarKey(long key) {
        Random rng = new Random(key);
        Settings s = new Settings();

        List<Integer> all = Arrays.asList(1, 2, 3, 4, 5);
        Collections.shuffle(all, rng);
        for (int i = 0; i < 3; i++) {
            s.rotors[i] = all.get(i);
        }

        for (int i = 0; i < 3; i++) {
            s.positions[i] = rng.nextInt(26);
        }

        String[] reflectors = {"A", "B", "C"};
        s.reflector = reflectors[rng.nextInt(3)];

        return s;
    }
}
