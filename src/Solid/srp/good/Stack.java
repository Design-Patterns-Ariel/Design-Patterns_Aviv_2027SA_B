package Solid.srp.good;

import java.util.ArrayDeque;
import java.util.Deque;

public class Stack {
    private final Deque<Integer> values = new ArrayDeque<>();

    public void push(int value) { values.push(value); }
    public int pop() { return values.pop(); }
    public int peek() { return values.element(); }
    public boolean isEmpty() { return values.isEmpty(); }
    public int size() { return values.size(); }
    public void clear() { values.clear(); }
}
