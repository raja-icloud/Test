import java.util.ArrayList;
import java.util.Comparator;
import java.util.IntSummaryStatistics;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.TreeMap;
import java.util.Vector;
import java.util.stream.Collectors;

public class CollectorsExample {
        
        public static void print(String s) {
                System.out.println(s);
        }

        public static void println(Object s) {
                System.out.println(s);
                System.out.println();
        }

        public static void main(String[] args) {

                User u1 = new User(1, "user1", "chennai", 10000, List.of("sports"));
                User u2 = new User(2, "user2", "trichy", 50000, List.of("music", "sports"));
                User u3 = new User(3, "user3", "trichy", 40000, List.of("music"));
                User u4 = new User(4, "user4", "chennai", 70000, List.of("art"));
                User u5 = new User(4, "user5", "chennai", 70000, List.of("art"));

                List<User> users = List.of(u1, u2, u3, u4, u5);

                print("---------------------------------------------------------------------");
                print("                         1. Collectors.toList                        ");
                print("---------------------------------------------------------------------");
                List<User> mutableList = users.stream().collect(Collectors.toList());
                Set<User> mutableList2 = users.stream().collect(Collectors.toSet());
                // List<User> mutableList = new ArrayList<>(List.of()) // new ArrayList<>(Arrays.asList())
                List<User> immutableList = mutableList.stream().collect(Collectors.toUnmodifiableList());
                Set<User> immutableSet = mutableList.stream().collect(Collectors.toUnmodifiableSet());
                Map<Integer, User> immutableMap = mutableList.stream().collect(Collectors.toUnmodifiableMap(u->u.id, u->u, (a, b)-> a));
                // List<User> immutableList = mutableList.stream().toList();
                // List<User> immutableList = Arrays.asList(u1, u2, u3, etc)
                println(immutableList);

                print("---------------------------------------------------------------------");
                print("                         2. Collectors.toCollection                  ");
                print("---------------------------------------------------------------------");
                List<User> linkedList = users.stream().collect(Collectors.toCollection(LinkedList::new));
                List<User> vectorList = linkedList.stream().collect(Collectors.toCollection(Vector::new));
                List<User> arrayList = vectorList.stream().collect(Collectors.toCollection(ArrayList::new));
                println(arrayList);

                print("---------------------------------------------------------------------");
                print("                         3. Collectors.joining                       ");
                print("---------------------------------------------------------------------");
                String json = users.stream().map((u)->u.name).collect(Collectors.joining(",", "[", "]"));
                // String json = users
                //         .stream().collect(Collectors.mapping(u->u.name, Collectors.toList()))
                //         .stream().collect(Collectors.joining(",", "[", "]"));
                String json2 = users
                        .stream().collect(Collectors.collectingAndThen(
                                Collectors.mapping(u->u.name, Collectors.toList()), 
                                (list)->list.toString()
                        ));
                println(json);

                print("---------------------------------------------------------------------");
                print("                         4. Collectors.counting                       ");
                print("---------------------------------------------------------------------");
                Long sizeOfStream = users.stream().map(u -> u.name).collect(Collectors.counting());
                println("sizeOfStream : " + sizeOfStream);

                print("---------------------------------------------------------------------");
                print("                         5. Collectors.summing                       ");
                print("---------------------------------------------------------------------");
                Integer sumOfInteger = users.stream().collect(Collectors.summingInt(u -> u.salary));
                Long sumOfLong = users.stream().collect(Collectors.summingLong(u -> u.salary));
                Double sumOfDouble = users.stream().collect(Collectors.summingDouble(u -> u.salary));
                println("sumOfInteger:" + sumOfInteger + ", sumOfLong:" + sumOfLong + ", sumOfDouble:" + sumOfDouble);

                print("---------------------------------------------------------------------");
                print("                         6. Collectors.averaging                     ");
                print("---------------------------------------------------------------------");
                Double aveOfInteger = users.stream().collect(Collectors.averagingInt(u -> u.salary));
                Double aveOfLong = users.stream().collect(Collectors.averagingLong(u -> u.salary));
                Double aveOfDouble = users.stream().collect(Collectors.averagingDouble(u -> u.salary));
                println("aveOfInteger:" + aveOfInteger + ", aveOfLong:" + aveOfLong + ", aveOfDouble:" + aveOfDouble);

                print("---------------------------------------------------------------------");
                print("                         6. Collectors.summarizingInt                ");
                print("---------------------------------------------------------------------");
                IntSummaryStatistics intSummary = users.stream().collect(Collectors.summarizingInt(u -> u.salary));
                println("intSummary:" + intSummary);

                print("---------------------------------------------------------------------");
                print("                         7. Collectors.groupingBy                    ");
                print("---------------------------------------------------------------------");
                Map<String, List<User>> groupingBy = users.stream().collect(Collectors.groupingBy(u -> u.city));
                Map<String, List<User>> groupingBy2 = users.stream().collect(Collectors.groupingByConcurrent(u -> u.city));
                System.out.println(groupingBy);

                print("---------------------------------------------------------------------");
                print("                         8. Collectors.mapping                       ");
                print("---------------------------------------------------------------------");
                Set<User> uniqueUsers = users.stream().collect(Collectors.mapping(u -> u, Collectors.toSet()));
                // Set<User> cities = users.stream().map(u->u).collect(Collectors.toSet());
                println(uniqueUsers);

                print("---------------------------------------------------------------------");
                print("                    9. Collectors.groupingBy with Mapping            ");
                print("---------------------------------------------------------------------");
                Map<String, List<String>> namesByCity =
                        users.stream().collect(Collectors.groupingBy(
                                u -> u.city,
                                Collectors.mapping(u -> u.name, Collectors.toList())
                        ));
                println(namesByCity);

                print("---------------------------------------------------------------------");
                print("                         10. Collectors.filtering                    ");
                print("---------------------------------------------------------------------");
                List<User> filteredUsers = users.stream().collect(Collectors.filtering(u -> u.salary > 50000, Collectors.toList()));
                // List<User> filteredUsers = users.stream().filter(u -> u.salary > 50000).toList();
                println(filteredUsers);

                print("---------------------------------------------------------------------");
                print("                11. Collectors.groupingBy with filtering             ");
                print("---------------------------------------------------------------------");
                Map<String, List<User>> filtered =
                users.stream().collect(Collectors.groupingBy(
                        u -> u.city,
                        Collectors.filtering(u -> u.salary > 50000, Collectors.toList())
                ));
                println(filtered);

                print("---------------------------------------------------------------------");
                print("                12. Collectors.groupingBy with flatMapping           ");
                print("---------------------------------------------------------------------");
                println(users.stream().collect(Collectors.groupingBy(
                        u -> u.city,
                        Collectors.flatMapping(u -> u.tags.stream(), Collectors.toSet())
                )));

                print("---------------------------------------------------------------------");
                print("                         13. Collectors.reduce                       ");
                print("---------------------------------------------------------------------");
                Integer reducedSalary = users.stream().collect(
                        Collectors.reducing(0, u -> u.salary, (acc, salary)->acc + salary
                ));
                println(reducedSalary);

                print("---------------------------------------------------------------------");
                print("                         13. Collectors.summingInt                   ");
                print("---------------------------------------------------------------------");
                println(users.stream().collect(Collectors.groupingBy(
                        u -> u.city,
                        Collectors.summingInt(u -> u.salary)
                )));

                print("---------------------------------------------------------------------");
                print("                         14. Collectors.summingInt                   ");
                print("---------------------------------------------------------------------");
                Map<String, List<User>> group3 = users.stream().collect(Collectors.groupingBy(
                        u -> u.city,
                        TreeMap::new,
                        Collectors.toList()
                ));
                println(group3);

                print("---------------------------------------------------------------------");
                print("                         15. Collectors.partitioningBy               ");
                print("---------------------------------------------------------------------");
                Map<Boolean, List<User>> partitions = users.stream().collect(Collectors.partitioningBy(u -> u.salary > 30000));
                // Map<Boolean, Long> partitions2 = users.stream().collect(Collectors.partitioningBy(u -> u.salary > 30000, Collectors.counting()));
                println(partitions);

                print("---------------------------------------------------------------------");
                print("                         16. Collectors.toMap                        ");
                print("---------------------------------------------------------------------");
                Map<Integer, User> idToName = users.stream().collect(Collectors.toMap(u -> u.id, u -> u, (a, b)-> a));
                println(idToName);
                println(users.stream().collect(Collectors.toMap(
                        u -> u.city,
                        u -> u.salary,
                        (a, b) -> a + b   // merge salaries of duplicate keys
                )));

                print("---------------------------------------------------------------------");
                print("                         17. Collectors.toConcurrentMap                        ");
                print("---------------------------------------------------------------------");
                Map<Integer, User> idToName2 = users.stream().collect(Collectors.toConcurrentMap(u -> u.id, u -> u, (a, b)-> a));
                println(idToName2);
                println(users.stream().collect(Collectors.toConcurrentMap(
                        u -> u.city,
                        u -> u.salary,
                        (a, b) -> a + b   // merge salaries of duplicate keys
                )));

                print("---------------------------------------------------------------------");
                print("                         18. Collectors.minBy                        ");
                print("---------------------------------------------------------------------");
                Optional<User> minSalaryUser = users.stream().collect(Collectors.minBy(Comparator.comparing(u -> u.salary)));
                println(minSalaryUser);

                print("---------------------------------------------------------------------");
                print("                         19. Collectors.maxBy                        ");
                print("---------------------------------------------------------------------");
                Optional<User> maxSalaryUser = users.stream().collect(Collectors.maxBy(Comparator.comparing(u -> u.salary)));
                println(maxSalaryUser);

                print("---------------------------------------------------------------------");
                print("                         20. Collectors.teeing                        ");
                print("---------------------------------------------------------------------");
                Map<String, Object> tee = users.stream().collect(
                        Collectors.teeing(
                                Collectors.summingInt(u -> u.salary),
                                Collectors.averagingDouble(u -> u.salary),
                                (sum, avg) -> Map.of("sum", sum, "average", avg)
                        )
                );
                println(tee);

        }

}