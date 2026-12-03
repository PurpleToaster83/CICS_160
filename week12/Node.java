public class Node<t> {
    private t val;
    private Node<t> next;

    Node(t v) {
        this.val = v;
        this.next = null;
    }

    public t getVal() {
        return this.val;
    }

    public Node<t> getNext() {
        return this.next;
    }

    public void setNext(Node<t> nn) {
        this.next = nn;
    }
}