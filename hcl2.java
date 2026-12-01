import java.util.function.Predicate;
public class hcl2 {
    public static void main(String args[]){
        Predicate<Integer> isEven = (percentage) -> percentage >60;
        System.out.println(isEven.test(70)); // true
        System.out.println(isEven.test(50)); // false
    }
}
