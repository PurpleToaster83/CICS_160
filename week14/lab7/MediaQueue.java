import java.util.LinkedList;
import java.util.Queue;

public class MediaQueue {
    private final Queue<Media> queue = new LinkedList<>();

    public void addToQueue(Media m) {
        if (m != null) {
            queue.offer(m);
        }
    }

    public void playNext() {
        Media next = queue.poll();
        if (next == null) {
            System.out.println("Queue is empty.");
            return;
        }
        next.play();
    }

    public boolean isEmpty() {
        return queue.isEmpty();
    }
}