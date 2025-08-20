import java.util.Arrays;
import java.util.List;

public class Foreach
{
    public static void main(String[] args)
    {
        List<String> list = Arrays.asList("Alice", "Bob", "Charlie", "Diana");

        list.forEach(item->System.out.print(item +" \t"));
    }
}
