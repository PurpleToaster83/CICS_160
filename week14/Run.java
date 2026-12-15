import java.util.ArrayList;

public class Run {
    public static void main(String[] args) {
        MyStack<Integer> s = new MyStack<Integer>();
        MyQueue<Integer> q = new MyQueue<Integer>();
    }
}

class MyStack<t> {
    private ArrayList<t> coll;

    MyStack() {
        this.coll = new ArrayList<t>();
    }

    boolean isEmpty() {
        return this.coll.size() == 0;
    }

    void push(t elem) {
        this.coll.add(elem);
    }

    t pop() {
        return this.coll.remove(this.coll.size() - 1);
    }

    t peek() {
        return this.coll.get(this.coll.size() - 1);
    }
}

class MyQueue<t> {
    private ArrayList<t> coll;

    MyQueue() {
        this.coll = new ArrayList<t>();
    }

    boolean isEmpty() {
        return this.coll.size() == 0;
    }

    void push(t elem) {
        this.coll.add(elem);
    }

    t pop() {
        return this.coll.remove(0);
    }

    t peek() {
        return this.coll.get(0);
    }
}