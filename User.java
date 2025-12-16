import java.util.List;

public class User implements Comparable<User> {
    int id;
    String name;
    String city;
    int salary;
    List<String> tags;

    User(int id, String name, String city, int salary, List<String> tags) {
        this.id = id;
        this.name = name;
        this.city = city;
        this.salary = salary;
        this.tags = tags;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getCity() { return city; }
    public int getSalary() { return salary; }


    @Override
    public boolean equals(Object o) {
        if (this == o) // compare current object (this) & given object (o)
            return true;
        if (!(o instanceof User)) // Type checking
            return false;
        return id == ((User) o).id; // check id of two object
    }

    @Override
    public String toString() {
        return String.format("{id:%d, name:\"%s\", city:\"%s\", salary:%d, tags:%s}",
                id, name, city, salary, tags);
    }

    // --------------------------------------------------
    // Comparable logic
    // Real-time: Default sorting by user ID
    // --------------------------------------------------
    @Override
    public int compareTo(User other) {
        return Integer.compare(this.id, other.id);
    }
}
