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

        while (tmp != null) {
            str += tmp.getNext().toString() + " → ";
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
}
