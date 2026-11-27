
public class AdminTest {

    public static void main(String[] args) {

        Admin admin = new Admin("admin", "admin123");

        boolean result = admin.login("admin", "admin123");

        if (result) {
            System.out.println("Login successful!");
        } else {
            System.out.println("Invalid credentials!");
        }
    }
}
