import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Guvi {
    public static void main(String[] args) {
        // -------- REAL-TIME DATA (Users from DB / API) --------
        User u1 = new User(1, "user1", "chennai", 10000, List.of("sports"));
        User u2 = new User(2, "user2", "trichy", 50000, List.of("music", "sports"));
        User u3 = new User(3, "user3", "trichy", 40000, List.of("music"));
        User u4 = new User(4, "user4", "chennai", 70000, List.of("art"));
        User u5 = new User(5, "user5", "chennai", 70000, List.of("art"));

        List<User> users = new ArrayList<>(Arrays.asList(u5, u4, u3, u1, u2));

        System.out.println(users.stream().filter(u -> u.getCity().equals("chennai")).toList());
    }

}
