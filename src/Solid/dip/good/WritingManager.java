package Solid.dip.good;

public class WritingManager {
    private final ICanWrite writable;
    public WritingManager(ICanWrite writable) { this.writable = writable; }
    public void doWriting(String str) { writable.write(str); }
}
