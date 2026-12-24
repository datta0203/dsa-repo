
/**
 * longest_word
 */
public class longest_word {

    void main() {
        IO.println(longestWord("what a wonderful world"));
    }

    private String longestWord(String sentence) {
        String maxString = "";
        for (String word : sentence.split(" ")) {
            if (word.length() >= maxString.length())
                maxString = word;
        }
        return maxString;
    }
}
