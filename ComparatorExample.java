import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class ComparatorExample {

    public static void main(String[] args) {

        // -------- REAL-TIME DATA (Users from DB / API) --------
        User u1 = new User(1, "user1", "chennai", 10000, List.of("sports"));
        User u2 = new User(2, "user2", "trichy", 50000, List.of("music", "sports"));
        User u3 = new User(3, "user3", "trichy", 40000, List.of("music"));
        User u4 = new User(4, "user4", "chennai", 70000, List.of("art"));
        User u5 = new User(5, "user5", "chennai", 70000, List.of("art"));

        List<User> users = new ArrayList<>(Arrays.asList(u5, u4, u3, u1, u2));

        // --------------------------------------------------
        // 1️⃣ Comparator.comparing()
        // Real-time: Sort users by name (UI display)
        // --------------------------------------------------
        users.sort(Comparator.comparing(User::getName));
        // user1, user2, user3, user4, user5

        // --------------------------------------------------
        // 2️⃣ Comparator.comparingInt()
        // Real-time: Sort users by salary (HR report)
        // --------------------------------------------------
        users.sort(Comparator.comparingInt(User::getSalary));
        // Lowest salary → Highest salary

        // --------------------------------------------------
        // 3️⃣ reversed()
        // Real-time: Highest salary first (top earners)
        // --------------------------------------------------
        users.sort(Comparator.comparingInt(User::getSalary).reversed());

        // --------------------------------------------------
        // 4️⃣ thenComparing()
        // Real-time: Group by city, then sort by salary
        // --------------------------------------------------
        users.sort(Comparator.comparing(User::getCity).thenComparingInt(User::getSalary));

        // --------------------------------------------------
        // 5️⃣ thenComparing() + reversed()
        // Real-time: Same city → highest salary first
        // --------------------------------------------------
        users.sort(Comparator.comparing(User::getCity).thenComparing(Comparator.comparingInt(User::getSalary).reversed()));

        // --------------------------------------------------
        // 6️⃣ nullsLast()
        // Real-time: Some users may not have name (DB issue)
        // --------------------------------------------------
        users.sort(Comparator.nullsLast(Comparator.comparing(User::getName)));

        // --------------------------------------------------
        // 7️⃣ comparing(Function, Comparator)
        // Real-time: Case-insensitive name sorting
        // --------------------------------------------------
        users.sort(Comparator.comparing(User::getName,String.CASE_INSENSITIVE_ORDER));

        // --------------------------------------------------
        // 8️⃣ naturalOrder()
        // Real-time: Default sorting for strings
        // --------------------------------------------------
        List<String> cities = new ArrayList<>(List.of("chennai", "trichy", "bangalore"));

        cities.sort(Comparator.naturalOrder());
        // bangalore, chennai, trichy

        // --------------------------------------------------
        // 9️⃣ reverseOrder()
        // Real-time: Descending order (latest first)
        // --------------------------------------------------
        cities.sort(Comparator.reverseOrder());
        // trichy, chennai, bangalore

        // --------------------------------------------------
        // 🔟 Custom compare() method
        // Real-time: Manual business logic
        // --------------------------------------------------
        Comparator<User> salaryComparator = (a, b) -> Integer.compare(a.getSalary(), b.getSalary());
        Collections.sort(users, salaryComparator);

        // --------------------------------------------------
        System.out.println(users);
    }
}
