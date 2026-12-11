import java.util.ArrayList;
import java.util.Stack;

public class ActionHistory {
    private final Stack<Media> history = new Stack<>();

    public void recordAdd(Media item) {
        if (item != null) {
            history.push(item);
        }
    }

    public boolean undoLastAdd(ArrayList<Media> library) {
        if (history.isEmpty() || library == null) {
            System.out.println("Nothing to undo.");
            return false;
        }
        Media lastAdded = history.pop();
        return library.remove(lastAdded);
    }

    public boolean isEmpty() {
        return history.isEmpty();
    }
}