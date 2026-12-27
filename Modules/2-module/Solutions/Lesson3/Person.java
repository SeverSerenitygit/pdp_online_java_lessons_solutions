package Lesson3;

public class Person {
    protected String name;
    protected long phone;
    private String password;

    void changePassword(String oldPassword, String newPassword) {
        if (this.password.equals(oldPassword)) {
            this.password = newPassword;
            System.out.println("Password successfully changed");
        } else {
            System.out.println("Old password is incorrect");
        }
    }
}
