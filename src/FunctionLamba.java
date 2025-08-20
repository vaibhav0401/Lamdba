import java.util.function.Function;

public class FunctionLamba
{
   public static void main(String[] args)
   {
      Function<String,Integer>  lenght = s -> s.length();

      System.out.println(lenght.apply("Hello")); // Output: 5

      Function<Integer,String> isEven = x->x%2==0? "Even": "Odd";
      System.out.println(isEven.apply(4)); // Output: true
      System.out.println(isEven.apply(5)); // Output: false
   }

}
