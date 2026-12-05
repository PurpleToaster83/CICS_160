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
        while (tmp != null) {
            str += tmp.toString() + " → ";
            tmp = tmp.getNext();
        }
        str += "end";
        return str;
    }

    public String backwardToString() {
        String str = "";
        Event tmp = end;

        while (tmp != null) {
            str = tmp.getPrevious().toString() + " → " + str + " ";
            tmp = tmp.getPrevious();
        }
        str = start + str;
        return str;
    }

    public void add(Event target) {
        add(target, false);
    }

    public void add(Event target, boolean front) {
        if(target == null || target.getPrevious() != null || target.getNext() != null) {
            throw new IllegalArgumentException();
        }

        if(front) {
            start.setPrevious(target);
            target.setNext(start);
            start = target;
        }
        else {
            end.setNext(target);
            target.setPrevious(end);
            end = target;
        }
        count++;
    }

    public void remove(Event target) {
        remove(target, false);
    }

    public void remove(Event target, boolean front) {
        Event temp;

        if(target == null) {
            throw new IllegalArgumentException();
        }

        if(!front) {
            temp = end;
            while(!temp.equals(target) && temp != null) {
                temp = temp.getPrevious();
            }

            if(temp == null) {
                throw new java.util.NoSuchElementException();
            }

            temp.getPrevious().setNext(target.getNext());
            temp.getNext().setPrevious(target.getPrevious());
            target.setNext(null);
            target.setPrevious(null);
        }
        else {
            temp = start;
            while(!temp.equals(target)) {
                temp = temp.getNext();

                if(temp == null) {
                    throw new java.util.NoSuchElementException();
                }
            }

            temp.getPrevious().setNext(target.getNext());
            temp.getNext().setPrevious(target.getPrevious());
            target.setNext(null);
            target.setPrevious(null);
        }

        if(target.equals(start)) {
            start = temp;
        }
        else if(target.equals(end)) {
            end = temp;
        }

        count--;
    }

    public void sort(boolean rev) {
        Event ptr = start;
        Event next = ptr.getNext();
        boolean swapped = true;

        if(rev) {
            do {
                ptr = start;
                swapped = false;
                while(ptr != null && ptr.getNext() != null) {
                    if(ptr.compareTo(ptr.getNext()) > 0) {
                        swapped = true;
                        next = ptr.getNext();
                        Event before = ptr.getPrevious();
                        Event after = next.getNext();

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

                        next.setPrevious(ptr);
                        next.setNext(next);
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
        else {
            do {
                ptr = start;
                swapped = false;
                while(ptr != null && ptr.getNext() != null) {
                    if(ptr.compareTo(ptr.getNext()) < 0) {
                        swapped = true;
                        next = ptr.getNext();
                        Event before = ptr.getPrevious();
                        Event after = next.getNext();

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
    }

    public void sort() {
        sort(false);
    }

    public void addSorted(Event target, boolean rev) {
        if(target == null || target.getNext() != null || target.getPrevious() != null) {
            throw new IllegalArgumentException();
        }

        Event ptr;
        if(rev) {
            ptr = end;
            while(target.compareTo(ptr) > 0) {
                ptr = ptr.getPrevious();
            }
        }
        else {
            ptr = start;
            while(target.compareTo(ptr) < 0) {
                ptr = ptr.getNext();
            }
        }
        target.setPrevious(ptr.getPrevious());
        ptr.getPrevious().setNext(target);
        ptr.setPrevious(target);
        target.setNext(ptr);
    }

    public void addSorted(Event target) {
        addSorted(target, false);
    }

    public void reverse() {
        Event ptr = start.getNext();
        end.setNext(ptr);
        while(ptr.getNext() != end) {
            Event tmp = ptr.getPrevious();
            ptr.setPrevious(ptr.getNext());
            ptr.setNext(tmp);
            ptr = ptr.getNext();
        }
        ptr.setNext(start);
        start.setNext(null);
        end.setPrevious(null);
        start = end;
        end = ptr.getNext();
    }
}
