package Solid.exercise.good;

public class EmailNotifier implements Notifier {
    public void send(String email, String message) { System.out.println("Email to " + email + ": " + message); }
}
