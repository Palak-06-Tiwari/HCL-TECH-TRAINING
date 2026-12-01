import java.util.function.Function;
public class andThen {

    public static void main(String[] args) {
    Function<Integer, Integer> multiplyByTwo = (n) -> n * 2;
    Function<Integer, Integer> addThree = (n) -> n + 10;
     Function<Integer, Integer>  result= multiplyByTwo.andThen(addThree);
    Function<Integer, Integer>  result1= multiplyByTwo.compose(addThree);
      System.out.println(result.apply(5)); 
      System.out.println(result1.apply(5)); 
    }
}
