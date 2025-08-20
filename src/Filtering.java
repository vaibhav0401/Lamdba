import java.util.Arrays;
import java.util.List;

public class Filtering
{
    public static void main(String[] args)
    {
       List<String> list = Arrays.asList("Alice", "Bob", "Charlie", "Diana", "Eve", "Alex", "anna");
      List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);

       List<String> filteredList = list.stream().filter(s-> s.toLowerCase().startsWith("a")).toList();
       numbers.stream().filter(n-> n%2==0).forEach(n-> System.out.print(n + " \t"));
       System.out.println();
       filteredList.forEach(item-> System.out.print(item + " \t"));
    }
}
