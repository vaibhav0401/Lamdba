import java.util.Arrays;
import java.util.List;

public class StreamDistinct
{
   public static void main(String[] args)
   {
      List<Integer> numbers = Arrays.asList(1, 2, 3,4, 5, 1,5, 3, 6, 7, 8, 9, 10);
      numbers.stream().distinct().forEach(n -> System.out.print(n + " \t"));
   }
}
