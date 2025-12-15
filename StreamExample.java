import java.util.*;
import java.util.function.Function;
import java.util.stream.*;

public class StreamExample {

    public static void main(String[] args) {

        // ===================== STREAM CREATION =====================

        List<Integer> numbers = List.of(1, 2, 3, 4, 5, 6);
        Stream<Integer> streamFromList = numbers.stream();

        Stream<Integer> streamOf = Stream.of(10, 20, 30);
        IntStream intStream = IntStream.range(1, 6); // 1,2,3,4,5
        IntStream intStreamClosed = IntStream.rangeClosed(1, 5); // 1..5

        // ===================== INTERMEDIATE OPERATIONS =====================

        // filter
        List<Integer> evenNumbers =
                numbers.stream()
                       .filter(n -> n % 2 == 0)
                       .toList(); // [2, 4, 6]

        // map
        List<Integer> squares =
                numbers.stream()
                       .map(n -> n * n)
                       .toList(); // [1, 4, 9, 16, 25, 36]

        // mapToInt
        int sumUsingMapToInt =
                numbers.stream()
                       .mapToInt(Integer::intValue)
                       .sum(); // 21

        // flatMap
        List<String> words = List.of("java spring", "mysql docker");
        List<String> flatWords =
                words.stream()
                     .flatMap(w -> Arrays.stream(w.split(" ")))
                     .toList(); // [java, spring, mysql, docker]

        // distinct
        List<Integer> distinctNumbers =
                Stream.of(1, 2, 2, 3, 3, 4)
                      .distinct()
                      .toList(); // [1,2,3,4]

        // sorted
        List<Integer> sortedAsc =
                Stream.of(5, 1, 4, 2)
                      .sorted()
                      .toList(); // [1,2,4,5]

        List<Integer> sortedDesc =
                Stream.of(5, 1, 4, 2)
                      .sorted(Comparator.reverseOrder())
                      .toList(); // [5,4,2,1]

        // limit
        List<Integer> limited =
                numbers.stream()
                       .limit(3)
                       .toList(); // [1,2,3]

        // skip
        List<Integer> skipped =
                numbers.stream()
                       .skip(3)
                       .toList(); // [4,5,6]

        // peek (for debugging)
        numbers.stream()
               .peek(n -> System.out.println("Value: " + n))
               .toList();

        // ===================== TERMINAL OPERATIONS =====================

        // forEach
        numbers.forEach(System.out::println);

        // count
        long count = numbers.stream().count(); // 6

        // findFirst
        Optional<Integer> first = numbers.stream().findFirst(); // Optional[1]

        // findAny
        Optional<Integer> any = numbers.stream().findAny();

        // anyMatch
        boolean hasEven =
                numbers.stream()
                       .anyMatch(n -> n % 2 == 0); // true

        // allMatch
        boolean allPositive =
                numbers.stream()
                       .allMatch(n -> n > 0); // true

        // noneMatch
        boolean noneNegative =
                numbers.stream()
                       .noneMatch(n -> n < 0); // true

        // reduce
        int sum =
                numbers.stream()
                       .reduce(0, Integer::sum); // 21

        // ===================== COLLECTORS =====================

        // toList
        List<Integer> list =
                numbers.stream().toList();

        // toSet
        Set<Integer> set =
                Stream.of(1, 2, 2, 3)
                      .collect(Collectors.toSet()); // [1,2,3]

        // joining
        String joined =
                List.of("Java", "Spring", "MySQL")
                    .stream()
                    .collect(Collectors.joining(", "));
        // Java, Spring, MySQL

        // groupingBy
        Map<Boolean, List<Integer>> groupedByEven =
                numbers.stream()
                       .collect(Collectors.groupingBy(n -> n % 2 == 0));
        // {false=[1,3,5], true=[2,4,6]}

        // partitioningBy
        Map<Boolean, List<Integer>> partitioned =
                numbers.stream()
                       .collect(Collectors.partitioningBy(n -> n > 3));
        // {false=[1,2,3], true=[4,5,6]}

        // counting
        Map<Integer, Long> countByValue =
                Stream.of(1, 2, 2, 3, 3, 3)
                      .collect(Collectors.groupingBy(
                          Function.identity(),
                          Collectors.counting()
                      ));

        // summarizingInt
        IntSummaryStatistics stats =
                numbers.stream()
                       .collect(Collectors.summarizingInt(Integer::intValue));
        // count, sum, min, max, average

        // ===================== PARALLEL STREAM =====================

        numbers.parallelStream()
               .forEach(System.out::println);

    }
}
