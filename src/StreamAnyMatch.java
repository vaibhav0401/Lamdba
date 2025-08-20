import java.util.Arrays;
import java.util.List;

public class StreamAnyMatch
{
   public static void main(String[] args)
   {
      List<String> list = Arrays.asList("Alice", "Bob", "Charlie", "Diana", "Eve", "Alex", "anna");
      boolean containsA =  list.stream().anyMatch(s-> s.startsWith("A")|| s.startsWith("a"));
      System.out.println("List contains a name starting with 'A' or 'a': " + containsA);
   }
}
