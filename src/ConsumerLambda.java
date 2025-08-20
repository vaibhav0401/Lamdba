import java.util.function.Consumer;

public class ConsumerLambda
{
   public static void main(String[] args)
   {
      Consumer<String> print =  s-> System.out.println(s);
      print.accept("Hello, World!"); // Output: Hello, World!
   }
}
