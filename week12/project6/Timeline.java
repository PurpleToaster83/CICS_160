import java.util.NoSuchElementException;

public class Timeline {
    Event start;
    Event end;
    int count;

    public Timeline() {
        this.start = null;
        this.end = null;
        this.count = 0;
    }

    public int size() {
        return count;
    }

    public Event getStart() {
        return this.start;
    }

    public Event getEnd() {
        return this.end;
    }

    public void setStart(Event newStart) {
        this.start = newStart;
    }

    public void setEnd(Event newEnd) {
        this.end = newEnd;
    }

    public String toString() {
        String str = "";
        Event tmp = start;

        str += "start → ";

        // loop over every events and add date with arrow
        while (tmp != null) {
            str += tmp.toString() + " → ";
            tmp = tmp.getNext();
        }
        str += "end";
        return str;
    }

    public String backwardToString() {
        String str = "end → ";

        // loop over events in reverse
        for(Event e = end; e != null; e = e.getPrevious()) {
            str += e + " → ";
        }
        return str + "start";
    }

    public void add(Event target, boolean front) {
        if(!isValid(target)) {
            throw new IllegalArgumentException();
        }

        if(front) { // insert at the begining
            insertBetween(null, target, start);
        }
        else { // insert at the end
            insertBetween(end, target, null);
        }
    }

    public void add(Event target) {
        add(target, false);
    }

    public void remove(Event target, boolean front) {
        Event current;
        Event before;
        Event after;

        if(target == null) {
            throw new IllegalArgumentException();
        }

        // start at the begining or end depending on front
        current = front ? start : end;

        // loop over events and either move backwards or forwards
        while(current != null && !current.equals(target)) {
            current = front ? current.getNext() : current.getPrevious();
        }
        if(current == null) {
            throw new NoSuchElementException();
        }

        // store the next and previous events
        before = current.getPrevious();
        after = current.getNext();


        // swap the previous/next for surronding events
        if(before == null) {
            start = after;
        }
        else {
            before.setNext(after);
        }
        if(after == null) {
            end = before;
        }
        else {
            after.setPrevious(before);
        }
        
        // remove the references to the removed node
        current.setNext(null);
        current.setPrevious(null);
        count--;
    }

    public void remove(Event target) {
        remove(target, false);
    }

    public void sort(boolean rev) {
        int c;
        Event next;
        Event before;
        Event after;
        boolean swapped;
        Event ptr;

        do {
            ptr = start;
            swapped = false;

            // loop over events
            while(ptr != null && ptr.getNext() != null) {

                // swap node based on a appropriate comparison
                c = ptr.compareTo(ptr.getNext());
                if(rev ? c < 0 : c > 0) {
                    swapped = true;

                    // set before and after variables and move event forward
                    next = ptr.getNext();
                    before = ptr.getPrevious();
                    after = next.getNext();

                    // set terminal event variables
                    if(before == null) {
                        start = next;
                    }
                    else {
                        before.setNext(next);
                    }
                    if(after == null) {
                        end = ptr;
                    }
                    else {
                        after.setPrevious(ptr);
                    }

                    // swap events
                    next.setPrevious(before);
                    next.setNext(ptr);
                    ptr.setPrevious(next);
                    ptr.setNext(after);
                }
                else {
                    ptr = ptr.getNext();
                }
            }
        }
        while(swapped);
    }

    public void sort() {
        sort(false);
    }

    public void addSorted(Event target, boolean rev) {
        if(!isValid(target)) {
            throw new IllegalArgumentException();
        }

        Event after = start;
        // loop over until find later event
        while(after != null && (rev ? target.compareTo(after) <= 0 : target.compareTo(after) >= 0)) {
            after = after.getNext();
        }

        // swap events around
        Event before = (after != null) ? after.getPrevious() : end;
        insertBetween(before, target, after);
    }

    public void addSorted(Event target) {
        addSorted(target, false);
    }

    public void reverse() {
        Event ptr = start;
        Event tmp;

        // loop over events
        while(ptr != null) {

            // swap previous and next pointers to be the other way
            tmp = ptr.getNext();
            ptr.setNext(ptr.getPrevious());
            ptr.setPrevious(tmp);
            ptr = tmp;
        }

        // swap start and end
        tmp = start;
        start = end;
        end = tmp;
    }

    private void insertBetween(Event before, Event target, Event after) {
        target.setPrevious(before);
        target.setNext(after);

        // a helper function to set before and after
        if(before == null) {
            start = target;
        }
        else {
            before.setNext(target);
        }
        if(after == null) {
            end = target;
        }
        else {
            after.setPrevious(target);
        }
        count++;
    }

    private boolean isValid(Event target) {
        // a helper function to check null conditions
        if(target == null || target.getPrevious() != null || target.getNext() != null) {
            return false;
        }
        return true;
    }

}
