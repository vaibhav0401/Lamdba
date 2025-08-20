import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class StreamToMap
{
   public static void main(String[] args)
   {
      List<String> list = List.of("Apple", "banana", "Cherry", "date", "Elderberry", "fig1231313", "grape");
      Map<String,Integer> map = list.stream().collect(Collectors.toMap(s-> s,String::length));
        map.forEach((k,v)-> System.out.println(k + " : " + v));
   }
}
