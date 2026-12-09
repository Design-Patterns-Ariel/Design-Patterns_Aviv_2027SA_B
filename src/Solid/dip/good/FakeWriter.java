package Solid.dip.good;

public class FakeWriter implements ICanWrite {
    private String lastMessage;
    public void write(String str) { lastMessage = str; }
    public String getLastMessage() { return lastMessage; }
}
