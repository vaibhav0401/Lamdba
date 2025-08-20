import java.util.Arrays;
import java.util.List;

public class Reduce
{
   public static void main(String[] args)
   {
      List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);
      int sum = numbers.stream().reduce(0, (a, b) -> a + b);
      int sum2 = numbers.stream().reduce(5, Integer::sum);

        System.out.println("Sum: " + sum); // Output: Sum: 15
        System.out.println("Sum2: " + sum2); // Output: Sum2: 15
   }
}
