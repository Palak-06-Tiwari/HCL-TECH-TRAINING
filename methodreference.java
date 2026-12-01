import java.util.function.Function;
public class methodreference {
    public static void main(String[] args) {
        // Using method reference to print a string using Funtion interface
        Function<String,Integer> converttoint = Integer::parseInt;
        System.out.println(converttoint.apply("123")); // 123
    }
}
