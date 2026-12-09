package Solid.isp.good;

public class Emailer {
    public void sendMsg(IEmailable contact, String msg) {
        System.out.println("Email to " + contact.getEmail() + ": " + msg);
    }
}
