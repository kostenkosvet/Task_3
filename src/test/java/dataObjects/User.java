package dataObjects;

public class User {

    private String email;
    private String password;
    private String name;

    public User(String email, String password, String name) {
        this.email = email;
        this.password = password;
        this.name = name;
    }

    public static User setRandomUser() {
        String unique = String.valueOf(System.currentTimeMillis());
        return new User(
                "user" + unique + "@test.com",
                "password123",
                "User" + unique
        );
    }

    public String getEmail() { return email; }
    public String getPassword() { return password; }
    public String getName() { return name; }

}
