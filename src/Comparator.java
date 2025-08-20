import java.util.Arrays;
import java.util.List;

public class Comparator
{
   public static void main(String[] args)
   {
      List<String> list = Arrays.asList("Apple", "banana", "Cherry", "date", "Elderberry", "fig1231313", "grape");
      list.sort(java.util.Comparator.comparingInt(String::length).thenComparing(String::compareToIgnoreCase));
        list.forEach(item -> System.out.print(item + " \t"));
   }
}
