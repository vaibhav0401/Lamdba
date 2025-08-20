import java.util.Arrays;
import java.util.IntSummaryStatistics;
import java.util.List;
import java.util.stream.Collectors;

public class StreamSummarizingInt
{
   public static void main(String[] args)
   {
      List<Integer> numbers  = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
      IntSummaryStatistics stats = numbers.stream().collect(Collectors.summarizingInt(Integer::intValue));
        System.out.println("Count: " + stats.getCount()); // Output: Count: 10
        System.out.println("Sum: " + stats.getSum()); // Output: Sum: 55
        System.out.println("Min: " + stats.getMin()); // Output: Min: 1
        System.out.println("Max: " + stats.getMax()); // Output: Max: 10
   }
}
