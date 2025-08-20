import java.util.List;
import java.util.Optional;

public class FindFirstStream
{
   public static void main(String[] args)
   {
      List<String> list  = List.of("Apple", "banana", "Cherry", "date", "Elderberry", "fig1231313", "grape");
      Optional<String> first = list.stream().filter(s-> s.startsWith("Z")).findFirst();
      first.ifPresentOrElse(s -> System.out.println("First element starting with 'Z': " + s),
      () -> System.out.println("No element found starting with 'Z'"));
   }
}
