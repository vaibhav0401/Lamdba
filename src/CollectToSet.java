import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class CollectToSet
{
   public static void main(String[] args)
   {
      List<String> list = Arrays.asList("Apple", "banana", "Cherry", "date", "Elderberry", "fig1231313", "grape",
                                         "Apple", "banana", "Cherry", "date", "Elderberry", "fig1231313", "grape");
      Set<String> set = list.stream().collect(Collectors.toSet());
        System.out.println("Set of strings : " + set);
   }
}
