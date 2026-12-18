package production.authentication;

public class Authentication {

    private final String name = "admin";
    private final String password = "123456";

    public boolean isAuthenticated(String name, String password) {
        return name.equals(this.name) && password.equals(this.password);
    }
}
