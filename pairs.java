import java.util.ArrayList;
import java.util.List;

public class pairs {

    public static List<List<String>> makePairs(List<String> elements) {
       List<List<String>> result = new ArrayList<>();
       

       for(int i = 0 ; i<= elements.size() - 2; i++){
         for(int j = i+1; j<=elements.size()-1; j++){
            result.add(List.of(elements.get(i), elements.get(j)));
         }
       }
       return result;
    }

    void main() {
        IO.println(makePairs(List.of("a","b","c")));
    }

}
