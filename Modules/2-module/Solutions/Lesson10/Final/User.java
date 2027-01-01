package Lesson10.Final;

public class User extends GenericClass{
    private String username;
    private String phone;
    private String password;
    private Role role;

    public User(String name, String phone, String password, Role role) {
        this.username = name;
        this.phone = phone;
        this.password = password;
        this.role = role;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public Role getRole() {
        return role;
    }

    public String getPassword() { return password; }

    public void setRole(Role role) {
        this.role = role;
    }

    public boolean setPassword(String oldPassword, String newPassword) {
        if (oldPassword.equals(password)) {
            password = newPassword;
            return true;
        } else {
            return false;
        }
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }
}
