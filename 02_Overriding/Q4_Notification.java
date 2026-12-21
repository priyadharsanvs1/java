// Q4. Notification system - runtime dispatch and the overloading trap

class Notification {
    public void sendNotification(String message) {
        System.out.println("General Notification: " + message);
    }
}

class EmailNotification extends Notification {
    @Override
    public void sendNotification(String message) {
        System.out.println("Email sent: " + message);
    }
}

class SMSNotification extends Notification {
    @Override
    public void sendNotification(String message) {
        System.out.println("SMS sent: " + message);
    }
}

class PushNotification extends Notification {
    @Override
    public void sendNotification(String message) {
        System.out.println("Push notification sent: " + message);
    }
}

// ---- The developer's version from the question (compiles, but is NOT overriding) ----
class LegacyNotification {
    protected void sendNotification(String message) {
        System.out.println("General Notification");
    }
}

class LegacyEmailNotification extends LegacyNotification {
    // Parameter type is Object, not String -> this is OVERLOADING
    public void sendNotification(Object message) {
        System.out.println("Email Notification");
    }

    /* If @Override were added above, the compiler would report:
       "method does not override or implement a method from a supertype" */
}

public class Q4_Notification {

    // accepts the base reference; the actual object decides the behaviour
    static void notifyUser(Notification n, String msg) {
        n.sendNotification(msg);
    }

    public static void main(String[] args) {
        System.out.println("--- Runtime dispatch ---");
        notifyUser(new EmailNotification(), "Meeting at 10 AM");
        notifyUser(new SMSNotification(), "Meeting at 10 AM");
        notifyUser(new PushNotification(), "Meeting at 10 AM");

        System.out.println("\n--- Developer's faulty version ---");
        LegacyNotification n = new LegacyEmailNotification();
        n.sendNotification("Hello");        // prints "General Notification": no overriding happened

        LegacyEmailNotification em = new LegacyEmailNotification();
        em.sendNotification("Hello");       // String is the closest match -> base method
        em.sendNotification((Object) "Hello");   // Object version (overload)
    }
}

/* ---------------------------------------------------------------
   Answers

   1. Is the derived method overriding the base method?
      -> No. sendNotification(Object) has a different parameter type from
         sendNotification(String), so the signatures differ. It is OVERLOADING.
         A Notification reference still calls the base version.

   2. Parameter type change vs return type change
      -> Parameter types are part of the method SIGNATURE; changing them creates
         a different (overloaded) method and is legal.
         The return type is NOT part of the signature. With the same signature,
         the return type must be the same (or covariant for reference types);
         otherwise it is a compile error.

   3. Same name, different parameter list - overridden?
      -> No. That is overloading. Overriding needs the same name and the same
         parameter list (plus a compatible return type, access and exceptions).

   4. How to achieve real overriding
      -> Use the same signature and no narrower access:
            @Override
            public void sendNotification(String message) { ... }

   5. Role of @Override
      -> It tells the compiler "this must override a superclass method". If the
         name, parameters, access or return type are wrong, compilation fails,
         catching mistakes like the Object/String one at compile time.
   --------------------------------------------------------------- */
