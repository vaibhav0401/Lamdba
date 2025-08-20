import java.util.stream.Collectors;
import java.util.stream.Stream;

public class StreamCreation
{
   public static void main(String[] args)
   {
      Stream<String> stream = Stream.of("Apple", "banana", "Cherry", "date", "Elderberry", "fig1231313", "grape");
      stream.forEach(s -> System.out.print(s + " \t"));
      System.out.println();

      Stream<String> stream1 = Stream.of("Apple", "banana", "Cherry", "date", "Elderberry", "fig1231313", "grape");
      stream1.limit(2).forEach(s -> System.out.print(s + " \t"));
      System.out.println();

      Stream<String> stream2 = Stream.of("Apple", "banana", "Cherry", "date", "Elderberry", "fig1231313", "grape");
      stream2.skip(2).forEach(s -> System.out.print(s + " \t"));
      System.out.println();

      Stream<String> stream3 = Stream.of("Apple", "banana", "Cherry", "date", "Elderberry", "fig1231313", "grape");
      stream3.peek(System.out::print).collect(Collectors.toList());


   }
}
