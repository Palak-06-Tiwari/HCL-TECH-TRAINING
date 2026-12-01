import java.util.Random;
import java.util.function.Supplier;
import java.time.LocalDateTime;
public class RandomNumber {
    public static void main(String[] args) {
        //generate random number between 0 to 100
        Supplier<Integer> random_number = () -> new Random().nextInt(100);
        System.out.println(random_number.get());
        //generate current date and time
        Supplier<LocalDateTime> currDateandTime= () -> LocalDateTime.now();
        System.out.println(currDateandTime.get());
    }
}
