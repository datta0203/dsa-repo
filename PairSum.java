import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class PairSum {

    public static List<Integer> pairSum(List<Integer> numbers, int target) {
        Map<Integer, Integer> indexMap = new HashMap<>();

        for (int i = 0; i < numbers.size(); i++) {
            int complement = target - numbers.get(i);
            if (indexMap.containsKey(complement)) {
                return List.of(indexMap.get(complement), i);
            }
            indexMap.put(numbers.get(i), i);
        }
        return List.of();
    }

    void main() {
        IO.println(pairSum(List.of(9,9), 18));
    }

}
