package Lesson2;

public class User {
    private String name;
    private String lastName;
    private long phoneNumber;
    private int age;
    boolean isMale;

    public User(String name, String lastName, long phoneNumber, int age, boolean isMale) {
        this.name = name;
        this.lastName = lastName;
        this.phoneNumber = phoneNumber;
        setAge(age);
        this.isMale = isMale;
    }

    public User() {

    }

    public boolean isMale() {
        return isMale;
    }

    public void setMale(boolean male) {
        isMale = male;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if (age > 0) {
            if (age < 150) {
                this.age = age;
            } else {
                System.out.println("Please Enter valid age");
            }
        } else {
            System.out.println("Please Enter age");
        }
    }

    public long getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(long phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public void printUser() {
        System.out.println("Ismi: %s %s, yoshi: %s, telefoni raqami: %s, erkakmi: %s".formatted(name, lastName, age, phoneNumber, isMale));
    }

    public static void main(String[] args) {
        User user1 = new User("bob", "fischer", 15429438, 34, false);
        user1.printUser();
    }
}
