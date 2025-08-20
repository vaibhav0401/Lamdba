import java.util.HashMap;
import java.util.Map;

public class MapIteration
{

   public static void main(String[] args)
   {
      Map<String,Integer> map = new HashMap<>();
        map.put("Alice", 25);
        map.put("Bob", 30);
        map.put("Charlie", 35);
        map.put("Diana", 28);
        map.forEach((key,value)-> System.out.println(key + " : " + value));
   }
}
