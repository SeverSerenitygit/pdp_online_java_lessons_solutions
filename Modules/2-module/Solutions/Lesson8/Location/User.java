package Lesson8.Location;

public class User {
    String name;
    String phone;
    Location location;

    {
        name = "Unknown";
        phone = "0";
        location = new Location("Unknown", "Unknown", 0);
    }

    public User(String name, String phone, Location location) {
        this.name = name;
        this.phone = phone;
        this.location = location;
    }

    public User() {

    }

    public static void main(String[] args) {
        // Creating User object without arguments
        User user1 = new User();
        System.out.println(user1.name);
        System.out.println(user1.phone);
        System.out.println(user1.location);

        // Creating User object with custom values
        Location loc1 = new Location("Tashkent", "Chilanzar", 12);

        User user2 = new User("John", "+998901234567", loc1);

        System.out.println(user2.name);
        System.out.println(user2.phone);
        System.out.println(user2.location);
    }
}
