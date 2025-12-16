import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class CollectionsExample {

    public static void main(String[] args) {

        // -------- REAL-TIME DATA (Users) --------
        User u1 = new User(1, "user1", "chennai", 10000, List.of("sports"));
        User u2 = new User(2, "user2", "trichy", 50000, List.of("music", "sports"));
        User u3 = new User(3, "user3", "trichy", 40000, List.of("music"));
        User u4 = new User(4, "user4", "chennai", 70000, List.of("art"));
        User u5 = new User(5, "user5", "chennai", 70000, List.of("art"));

        // User list (order may come from DB or API)
        List<User> users =
                new ArrayList<>(Arrays.asList(u5, u4, u3, u1, u2));

        // --------------------------------------------------
        // 1️⃣ SORTING – Real-time: Sort users by name (UI display)
        // --------------------------------------------------
        Collections.sort(users, Comparator.comparing(u -> u.name));
        // Output: user1, user2, user3, user4, user5

        // --------------------------------------------------
        // 2️⃣ SORTING – Real-time: Sort users by salary (HR report)
        // --------------------------------------------------
        Collections.sort(users, Comparator.comparing(u -> u.salary));
        // Lowest salary → Highest salary

        // --------------------------------------------------
        // 3️⃣ SORTING (DESC) – Real-time: Highest salary first
        // --------------------------------------------------
        Collections.sort(users, Comparator.comparing(User::getSalary).reversed());

        // --------------------------------------------------
        // 4️⃣ REVERSE – Real-time: Latest records first
        // --------------------------------------------------
        Collections.reverse(users);
        // Used in: activity logs, recent users

        // --------------------------------------------------
        // 5️⃣ SHUFFLE – Real-time: Random user selection
        // --------------------------------------------------
        Collections.shuffle(users);
        // Used in: random winners, recommendations

        // --------------------------------------------------
        // 6️⃣ ROTATE – Real-time: Move last user to top
        // --------------------------------------------------
        Collections.rotate(users, 1);
        // Used in: carousel UI, banner rotation

        // --------------------------------------------------
        // 7️⃣ BINARY SEARCH – Real-time: Fast lookup (sorted list only)
        // --------------------------------------------------
        Collections.sort(users, Comparator.comparing(User::getId)); // MUST sort first

        int index = Collections.binarySearch(
                users,
                u3,
                Comparator.comparing(User::getId)
        );

        System.out.println("User3 found at index: " + index);

        // --------------------------------------------------
        // 8️⃣ MIN / MAX – Real-time: Salary analytics
        // --------------------------------------------------
        User minSalaryUser =
                Collections.min(users, Comparator.comparing(User::getSalary));

        User maxSalaryUser =
                Collections.max(users, Comparator.comparing(User::getSalary));

        System.out.println("Min Salary User: " + minSalaryUser.name);
        System.out.println("Max Salary User: " + maxSalaryUser.name);

        // --------------------------------------------------
        // 9️⃣ UNMODIFIABLE LIST – Real-time: Safe API response
        // --------------------------------------------------
        List<User> readOnlyUsers =
                Collections.unmodifiableList(users);
        // readOnlyUsers.add(u1); ❌ Throws UnsupportedOperationException

        // --------------------------------------------------
        // 🔟 FREQUENCY – Real-time: Count city occurrences
        // --------------------------------------------------
        List<String> cities =
                users.stream().map(u -> u.city).toList();

        int chennaiCount =
                Collections.frequency(cities, "chennai");

        System.out.println("Chennai users count: " + chennaiCount);

        // --------------------------------------------------
        System.out.println(users);
    }
}
