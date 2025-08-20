import java.util.Collections;
import java.util.List;
import java.util.Comparator;

public class SortedStream
{
   public static void main(String[] args)
   {
      List<String> list = List.of("Apple", "banana", "Cherry", "date", "Elderberry", "fig1231313", "grape");
      list.stream().sorted().forEach(item -> System.out.print(item + " \t"));
      System.out.println();
      list.stream().sorted(Comparator.reverseOrder()).forEach(item -> System.out.print(item + " \t"));
      System.out.println();
      list.stream().sorted(Comparator.comparing(String::length)).forEach(item -> System.out.print(item + " \t"));
      System.out.println();
      list.stream().sorted(Comparator.comparing(String::length).reversed()).forEach(item -> System.out.print(item + " \t"));
   }
}
