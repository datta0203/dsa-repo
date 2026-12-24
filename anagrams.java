import java.util.HashMap;
import java.util.Map;

public class anagrams {

    public static boolean areAnagrams(String s1, String s2) {
        if (s1.length() != s2.length())
            return false;
        Map<Character, Integer> characterCount = new HashMap<>();

        for (int i = 0; i < s1.length(); i++) {
            Character c = s1.charAt(i);
            if (characterCount.containsKey(c)) {
                characterCount.put(c, characterCount.get(c) + 1);
            } else
                characterCount.put(c, 1);
        }

        for (int i = 0; i < s2.length(); i++) {
            Character c = s2.charAt(i);
            if (!characterCount.containsKey(c))
                return false;
            else
                characterCount.put(c, characterCount.get(c) - 1);
        }

        return characterCount.values().stream().allMatch(c -> c == 0);
    }

    void main() {
        // IO.println(areAnagrams("restful", "fluster"));
        IO.println(areAnagrams("monkeyswrite", "newyorktimes"));
    }
}
