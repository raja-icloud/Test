import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;
import java.util.stream.DoubleStream;
import java.util.stream.IntStream;
import java.util.stream.LongStream;
import java.util.stream.Stream;

public class Guvi {
    public static void main(String[] args) {
        Stream<Integer> numbers = Stream.of(55, 77, 33, 21, 89);
        Integer[] numList = (Integer[]) numbers.sorted((a, b) -> a - b).toArray();

        System.out.println(numList);

                
    }

}
