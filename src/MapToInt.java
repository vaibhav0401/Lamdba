import java.util.List;

public class MapToInt
{

   public static void main(String[] args)
   {
      List<String> list = List.of("Apple", "banana", "Cherry", "date", "Elderberry", "fig1231313", "grape");
      list.stream().mapToInt(String::length)
            .forEach(length -> System.out.print(length + " \t"));
   }
}
