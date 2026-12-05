public class EnigmaMain {

    // [22, 9, 25] -> "22o09o25"
    public static String encode(int[] numbers) {
        String result = "";
        for (int i = 0; i < numbers.length; i++) {
            if (i > 0) {
                result += "o";
            }
            result += String.format("%02d", numbers[i]);
        }
        return result;
    }

    // "22o09o25" -> [22, 9, 25]
    public static int[] decode(String code) {
        String[] parts = code.split("o");
        int[] result = new int[parts.length];
        for (int i = 0; i < parts.length; i++) {
            result[i] = Integer.parseInt(parts[i]);
        }
        return result;
    }
}
