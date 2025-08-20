import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class StreamGroupingBy
{
   public static void main(String[] args)
   {
      List<String> list = Arrays.asList("Apple", "banana", "Cherry", "date", "Elderberry", "fig1231313", "grape");
      Map<String,Long> frequency  = list.stream().collect(Collectors.groupingBy(s->s, Collectors.counting()));
      frequency.forEach((k,v)-> System.out.println( k + ": " + v));
      System.out.println();
      Map<Integer,List<String>> map = list.stream().collect(Collectors.groupingBy(String::length));
      map.forEach((k,v)-> System.out.println("Length: " + k + " -> " + v));

      System.out.println();
        // Using Collectors.toMap to create a map with string as key and its length as value
      Map<String,Integer> listToMap = list.stream().collect(Collectors.toMap(s-> s,String::length));
      listToMap.forEach((k,v)-> System.out.println(k + " : " + v));

   }
}
