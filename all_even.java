import java.util.List;

public class all_even {

    public static boolean allEven(List<Integer> nums) {
        for (Integer num : nums) {
            if(Math.abs(num)%2 != 0) return false;
        }
        return true;
    }

    public static boolean isPrime(int number) {
    // todo
    if(number == 1) return false;
    for(int i = 2;i<Math.sqrt(number);i++){
        if(number%i == 0) return false;
    }
    return true;
  }

    void main() {
      //  IO.println(allEven(List.of(4, 90, 68, 6, -2))); // true
     //   IO.println(allEven(List.of(4, 5, 6)));
        IO.println(isPrime(15));
    }

}
