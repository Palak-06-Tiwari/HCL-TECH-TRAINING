//combining predicactes with stream 
//find all numbers which are even from the list

import java.util.List;
import java.util.function.Predicate;
public class predicatewithstream {
    public static void main(String[] args) {
        List<Integer> numbers = List.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        Predicate<Integer> isEven = (n) -> n % 2 == 0;
        numbers.stream().filter(isEven).forEach(System.out::println);
    }
}
