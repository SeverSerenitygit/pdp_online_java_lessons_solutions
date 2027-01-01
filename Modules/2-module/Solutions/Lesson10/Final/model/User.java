package Lesson10.Final.model;

public class User extends GenericClass {
    private String username;
    private String password;
    private Role role;

    public User(String name, String password, Role role) {
        this.username = name;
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

    /**
     * method to change password
     * @param oldPassword giving old password for authentication
     * @param newPassword providing new password if successfully authenticated
     * @return {@code true} if password has successfully changed {@code false} otherwise
     */
    public boolean setPassword(String oldPassword, String newPassword) {
        if (oldPassword.equals(password)) {
            password = newPassword;
            return true;
        } else {
            return false;
        }
    }

}
