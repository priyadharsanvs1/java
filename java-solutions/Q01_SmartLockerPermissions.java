class Permissions {
    static final int ENTER = 1;
    static final int LOCK = 2;
    static final int GUEST = 4;
    static final int FREEZE = 8;

    static int grant(int current, int flag) {
        return current | flag;
    }

    static int revoke(int current, int flag) {
        return current & ~flag;
    }

    static boolean has(int current, int flag) {
        return (current & flag) == flag;
    }

    static int toggle(int current, int flag) {
        return current ^ flag;
    }

    static String describe(int current) {
        int[] flags = { ENTER, LOCK, GUEST, FREEZE };
        String[] names = { "ENTER", "LOCK", "GUEST", "FREEZE" };

        StringBuilder out = new StringBuilder();
        for (int i = 0; i < flags.length; i++) {
            if (has(current, flags[i])) {
                if (out.length() > 0) {
                    out.append('|');
                }
                out.append(names[i]);
            }
        }
        return out.length() == 0 ? "NONE" : out.toString();
    }
}

public class Q01_SmartLockerPermissions {
    public static void main(String[] args) {
        int p = 0;
        System.out.println("Start:        " + Permissions.describe(p) + " (" + p + ")");

        p = Permissions.grant(p, Permissions.ENTER);
        System.out.println("Grant ENTER:  " + Permissions.describe(p) + " (" + p + ")");

        p = Permissions.grant(p, Permissions.GUEST);
        System.out.println("Grant GUEST:  " + Permissions.describe(p) + " (" + p + ")");

        p = Permissions.toggle(p, Permissions.LOCK);
        System.out.println("Toggle LOCK:  " + Permissions.describe(p) + " (" + p + ")");

        p = Permissions.revoke(p, Permissions.ENTER);
        System.out.println("Revoke ENTER: " + Permissions.describe(p) + " (" + p + ")");

        System.out.println("Has GUEST? " + Permissions.has(p, Permissions.GUEST));
        System.out.println("Has ENTER? " + Permissions.has(p, Permissions.ENTER));
    }
}
