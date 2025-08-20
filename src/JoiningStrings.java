import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class JoiningStrings
{
   public static void main(String[] args)
   {
      List<String> list = Arrays.asList("Apple", "banana", "Cherry", "date", "Elderberry", "fig1231313", "grape");
      String joined = list.stream().collect(Collectors.joining(","));
        System.out.println("Joined string: " + joined);

        String joinedWithoutDelimiter = list.stream().collect(Collectors.joining());
        System.out.println("Joined string without delimiter: " + joinedWithoutDelimiter);
   }
}
