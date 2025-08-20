@FunctionalInterface
interface Calculator
{
   int calculate(int a, int b);
}

@FunctionalInterface
interface Greeting
{
   String greet(String name);
}

@FunctionalInterface
interface Area
{
   double Calculate(double radius);
}
public class CustomFunctionalInterface
{
   public static void main(String[] args)
   {
      Greeting welcome = (name) -> "Hello "+name;
      Calculator add = (a,b)-> a+b;
      Calculator subtract = (a,b)-> a-b;
      Calculator multiply = (a,b)-> a*b;
      Area circleArea = (radius) -> Math.PI*radius*radius;
      Area squareArea = (side)-> side*side;
      System.out.println("Addition: " + add.calculate(5, 3));
      System.out.println("Subtraction: " + subtract.calculate(5, 3));
      System.out.println("Multiplication: " + multiply.calculate(5, 3));
      System.out.println("Greeting: " + welcome.greet("Alice"));
      System.out.println("Area of Circle with radius 5: " + circleArea.Calculate(5));
        System.out.println("Area of Square with side 4: " + squareArea.Calculate(4));


   }

}

