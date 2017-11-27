import java.util.Deque;
import java.util.LinkedList;

public final class QueueUsingTwoStacks {
    private final Deque<Integer> incoming = new LinkedList<>();
    private final Deque<Integer> outgoing = new LinkedList<>();

    public void enqueue(int value) {
        incoming.push(value);
    }

    public int dequeue() {
        prepareFront();
        return outgoing.pop();
    }

    public int peek() {
        prepareFront();
        return outgoing.element();
    }

    public boolean isEmpty() {
        return incoming.isEmpty() && outgoing.isEmpty();
    }

    private void prepareFront() {
        if (outgoing.isEmpty()) {
            while (!incoming.isEmpty()) outgoing.push(incoming.pop());
        }
    }

    public static void main(String[] args) {
        QueueUsingTwoStacks queue = new QueueUsingTwoStacks();
        queue.enqueue(10);
        queue.enqueue(20);
        System.out.println(queue.peek());
        queue.enqueue(30);
        System.out.println(queue.dequeue());
        System.out.println(queue.dequeue());
        System.out.println(queue.dequeue());
        System.out.println(queue.isEmpty());
    }
}
