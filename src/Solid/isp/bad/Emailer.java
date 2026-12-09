package Solid.isp.bad;

public class Emailer {
    public void sendMsg(Contact contact, String msg) {
        System.out.println("Email to " + contact.getEmail() + ": " + msg);
    }
}
