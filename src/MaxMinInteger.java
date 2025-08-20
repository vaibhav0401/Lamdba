import java.util.List;

public class MaxMinInteger
{
   public static void main(String[] args)
   {
      List<Integer> numbers  = List.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
      int max =  numbers.stream().mapToInt(Integer::intValue).max().orElse(Integer.MIN_VALUE);
      System.out.println("Max: " + max); // Output: Max: 10

      int min = numbers.stream().mapToInt(Integer::intValue).min().orElse(Integer.MAX_VALUE);
        System.out.println("Min: " + min); // Output: Min: 1
   }
}
