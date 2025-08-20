import java.util.function.Predicate;

public class SupplierCheck
{
   public static void main(String[] args)
   {
      Predicate<String> isempty = s -> s.isEmpty();

      System.out.println(isempty.test("Hello")); // false
        System.out.println(isempty.test("")); // true
   }
}
