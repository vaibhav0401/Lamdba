import java.util.List;

public class AllMatchStream
{
   public static void main(String[] args)
   {
      List<Integer> allEven = List.of(2, 4, 6, 8, 10);
      boolean isAllEven = allEven.stream().allMatch(n-> n%2==0);
      System.out.println("All numbers are even: " + isAllEven); // Output: true
   }
}
