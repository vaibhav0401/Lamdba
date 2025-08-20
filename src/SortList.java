import java.util.Arrays;
import java.util.List;

public class SortList
{
   public static void main(String[] args)
   {
      List<String> list = Arrays.asList("Alice", "Bob", "Charlie", "Diana", "Eve", "Alex", "anna");
      list.sort((s1,s2)-> s1.compareToIgnoreCase(s2));
      list.forEach(item -> System.out.print(item + " \t"));
      System.out.println();
      list.sort((s1,s2)-> s2.compareToIgnoreCase(s1));
      list.forEach(item -> System.out.print(item + " \t"));


      //sort based on lowercase also
//      list.sort((s1,s2)-> {
//         if(Character.isLowerCase(s1.charAt(0)) && Character.isUpperCase(s2.charAt(0))) {
//            return -1; // s1 comes after s2
//         } else if(Character.isUpperCase(s1.charAt(0)) && Character.isLowerCase(s2.charAt(0))) {
//            return 1; // s1 comes before s2
//         }
//         return s1.compareToIgnoreCase(s2);});
//      list.forEach(item -> System.out.print(item + " \t"));
   }
}
