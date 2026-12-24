import java.util.HashMap;
import java.util.Map;

public class MostFrequentChar {

    public static char mostFrequentChar(String s) {
        Map<Character, Integer> freMap = new HashMap<>();
        char mostFrequentChar = Character.MIN_VALUE;
        int maxCount = 0;
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (freMap.containsKey(c)) {
                freMap.put(c, freMap.get(c) + 1);
            } else {
                freMap.put(c, 1);
            }

            if (freMap.get(c) > maxCount) {
                maxCount = freMap.get(c);
                mostFrequentChar = c;
            } else if (freMap.get(c) == maxCount) {
                if (s.indexOf(c) < s.indexOf(mostFrequentChar)) {
                    mostFrequentChar = c;
                }
            }
        }
        return mostFrequentChar;
    }

    void main() {
        IO.println(mostFrequentChar("riverbed"));
        IO.println(mostFrequentChar("mississippi"));
        IO.println(mostFrequentChar("abcd"));
        IO.println(mostFrequentChar("abby"));
    }

}
