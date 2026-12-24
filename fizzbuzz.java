import java.util.ArrayList;
import java.util.List;

public class fizzbuzz {
    
    public static List<Object> fizzBuzz(int n) {
      List<Object> list = new ArrayList<>();
      
      for(int i = 1;i<=n;i++){
        if(i%3 == 0 && i%5 != 0) list.add("fizz");
        else if(i%3 != 0 && i%5 == 0) list.add("buzz");
        else if(i%3 == 0 && i%5 == 0) list.add("fizzbuzz");
        else list.add(i);
      }
      return list;
  }

    void main() {
        IO.println(fizzBuzz(16));
    }
}
