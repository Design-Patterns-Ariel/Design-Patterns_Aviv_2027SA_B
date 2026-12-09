package Solid.isp.good;

public class Dialler {
    public void makeCall(IDialable contact) {
        System.out.println("Calling " + contact.getTelephone());
    }
}
