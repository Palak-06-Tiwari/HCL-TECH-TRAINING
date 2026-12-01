//function (one type of funtional interface)-->one input and one output used for transformation <T,R>
import java.util.function.Function;
public class function {
    public static void main(String[] args) {
        Function<Integer, Integer> square = (n) -> n * n;
        System.out.println(square.apply(5)); // 25
        System.out.println(square.apply(10)); // 100


        
    }
}
