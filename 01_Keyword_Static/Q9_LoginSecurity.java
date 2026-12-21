// Q9. Login Security Management System

class User {
    private static final int MAX_ATTEMPTS;

    // static block: security policy loaded before any user operation
    static {
        MAX_ATTEMPTS = 3;
        System.out.println("[Policy loaded] Max login attempts = " + MAX_ATTEMPTS);
    }

    private final String username;
    private final String password;
    private int attempts = 0;
    private boolean locked = false;

    User(String username, String password) {
        this.username = username;
        this.password = password;
    }

    // static: common check usable for any user
    static boolean canAttemptLogin(User u) {
        return !u.locked && u.attempts < MAX_ATTEMPTS;
    }

    void login(String enteredPassword) {
        if (!canAttemptLogin(this)) {
            System.out.println(username + ": Account is LOCKED. Contact admin.");
            return;
        }
        if (password.equals(enteredPassword)) {
            attempts = 0;
            System.out.println(username + ": Login successful.");
        } else {
            attempts++;
            System.out.println(username + ": Incorrect password (attempt " + attempts + "/" + MAX_ATTEMPTS + ")");
            if (attempts >= MAX_ATTEMPTS) {
                locked = true;
                System.out.println(username + ": Account locked after " + MAX_ATTEMPTS + " failed attempts.");
            }
        }
    }
}

public class Q9_LoginSecurity {
    public static void main(String[] args) {
        User u1 = new User("alice", "pass123");
        User u2 = new User("bob", "secret");
        User u3 = new User("carol", "qwerty");

        // alice: successful login
        u1.login("pass123");

        // bob: one wrong, then success
        u2.login("wrong");
        u2.login("secret");

        // carol: three wrong attempts -> locked, then a fourth try
        u3.login("abc");
        u3.login("def");
        u3.login("ghi");
        u3.login("qwerty");

        System.out.println("Can alice try again? " + User.canAttemptLogin(u1));
        System.out.println("Can carol try again? " + User.canAttemptLogin(u3));
    }
}
