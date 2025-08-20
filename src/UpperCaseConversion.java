import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class UpperCaseConversion
{
   public static void main(String[] args)
   {
      List<String> list = Arrays.asList("Apple", "banana", "Cherry", "date", "Elderberry", "fig1231313", "grape");
      List<String> upperCaseList=list.stream().map(String::toUpperCase).collect(Collectors.toList());
        upperCaseList.forEach(item -> System.out.print(item + " \t"));
   }
}
