import java.util.Optional;

public class OptionalCheck
{
   public static void main(String[] args)
   {
     Optional<String> optionalString = Optional.of("Hello, World!");
      optionalString.ifPresent(s-> System.out.println(s));
        optionalString.ifPresentOrElse(
             s -> System.out.println("Value is present: " + s),
             () -> System.out.println("Value is not present")
        );
   }
}
